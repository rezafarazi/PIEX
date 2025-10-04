package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.sorapp.jowncms.jowncms.Service.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.file_tbl;
import com.sorapp.jowncms.jowncms.Models.kyc_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Concepts.IFileUpload;
import com.sorapp.jowncms.jowncms.Service.ImageProccess.ImageProccess_Service;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import com.sorapp.jowncms.jowncms.Service.Users.Users_Service;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.warrenstrange.googleauth.GoogleAuthenticatorQRGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Nullable;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/User/Panel")
public class AppProfileController
{
    @Autowired
    EncriptService Encription;

    @Autowired
    Users_Service UserService;

    @Autowired
    IFileUpload FileUploadRepo;

    @Autowired
    KYC_Service KYCService;

    @Autowired
    ImageProccess_Service ImageProccess;

    @Value("${FileManager}")
    String UploadPath;

    @Value("${FileManagerTemp}")
    String TempPath;


    private final GoogleAuthenticator gAuth;


    @GetMapping("/Profile")
    public ModelAndView Profile(HttpServletRequest request)
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Profile");

        //Get user profile data
        result.addObject("profile",UserService.GetUser(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()));

        result.setViewName("Application/profile");


        int KYC_ID = KYCService.CheckExistKYC(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId());
        if(KYC_ID<=0)
        {
            result.addObject("message","We are experiencing server issues. Please try again later.");
            return result;
        }

        //Get kyc
        kyc_tbl KYC=KYCService.GetKYC(KYC_ID);
        result.addObject("KYC",KYC);

        if(KYC.getStatus().equals("1"))
        {
            result.addObject("message","Your KYC has been accepted. You can now use PiEx.");
        }
        else if(KYC.getStatus().equals("0"))
        {
            result.addObject("message","Your KYC is incomplete. Please fill it out.");
        }
        else if(KYC.getStatus().equals("3"))
        {
            result.addObject("message","Your KYC was rejected. Please resubmit your information.");
        }
        else if(KYC.getStatus().equals("2"))
        {
            result.addObject("message","Your KYC has been submitted to the admin. Please wait.");
        }

        return result;
    }


    @PostMapping("/KYCSubmit")
    public String SubmitKYC(HttpServletRequest request,@RequestParam String full_name,@RequestParam String brith_date,@RequestParam String sin,@RequestParam String ra,@RequestParam String phone,@RequestParam String email,@RequestParam String sex,MultipartFile kycIdDoc,MultipartFile kycAddressDoc,MultipartFile kycSelfie) throws Exception
    {
        //Get check kyc exist
        int KYC_ID = KYCService.CheckExistKYC(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId());
        if(KYC_ID<=0)
        {
            return "redirect:/User/Panel/Profile?message=Your KYC data is under review by the admin.";
        }

        //Get kyc
        kyc_tbl KYC=KYCService.GetKYC(KYC_ID);

        if(KYC.getStatus().equals("0") || KYC.getStatus().equals("3"))
        {
            KYC.setFull_name(full_name);
            KYC.setBirth_date(brith_date);
            KYC.setSin(sin);
            KYC.setResidential_address(ra);
            KYC.setPhone(phone);
            KYC.setEmail(email);
            KYC.setGender(sex);
            KYC.setStatus("2");

            if (kycIdDoc != null) {
                KYC.setUvi_file(FileUploadRepo.UploadFile_Repo(kycIdDoc));
            }

            if (kycAddressDoc != null) {
                KYC.setUpoa_file(FileUploadRepo.UploadFile_Repo(kycAddressDoc));
            }

            if (kycSelfie != null) {
                KYC.setuswi_file(FileUploadRepo.UploadFile_Repo(kycSelfie));
            }

            KYCService.UpdateKYC(KYC);

            return "redirect:/User/Panel/Profile?message=Your KYC data is under review by the admin.";
        }
        else
        {
            return "redirect:/User/Panel/Profile?message=You cannot change your KYC data until the admin grants permission.";
        }
    }


    @PostMapping("/Profile")
    public String ProfileChange(HttpServletRequest request, HttpServletResponse response, @Nullable MultipartFile profileImage, @RequestParam String name, @RequestParam String family, @RequestParam String phone, @RequestParam String newPassword, @RequestParam String rnewPassword) throws Exception
    {
        //Check password and confirm password
        if(!newPassword.equals(rnewPassword))
        {
            return "redirect:/User/Panel/Profile?message=Your new password and confirmation password do not match.";
        }

        if(!profileImage.isEmpty())
        {
            file_tbl profile_image=FileUploadRepo.UploadFile_Repo(profileImage);

            //Get resize profile image
            file_tbl resizedFileProfileImage = ImageProccess.resizeImageAndGetFileTbl(
                    profile_image.getFile_address(),
                    UploadPath,
                    250,
                    250
            );

//            response.addCookie(new Cookie("profile_image", profile_image.getFile_hash()));
            Cookie cookie = new Cookie("profile_image", profile_image.getFile_hash());

            cookie.setPath("/");
            cookie.setMaxAge(7 * 24 * 60 * 60);
            cookie.setHttpOnly(true);
            cookie.setSecure(true);

            response.addCookie(cookie);

            //Get update profile
            UserService.UpdateProfile(
                    UserService.GetUser(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()),
                    name, family, phone, newPassword,profile_image
            );
        }
        else
        {
            //Get update profile
            UserService.UpdateProfile(
                    UserService.GetUser(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()),
                    name, family, phone, newPassword
            );
        }

        return "redirect:/User/Panel/Profile?message=Your profile has been updated successfully.";
    }


    @GetMapping("/Profile/Active2AF")
    public ModelAndView Active2AF()
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Active 2AF");

        result.addObject("qrcode","/User/Panel/Profile/Active2F/QRCODE");

        result.setViewName("Application/active2af");
        return result;
    }


    @RequestMapping("/Profile/Active2F/QRCODE")
    public void GetActive2FQR(HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        SetAuthToken(response,request, UserAuthCheckMiddleware.getAuthenticatedUser(request).getUsername(),UserAuthCheckMiddleware.getAuthenticatedUser(request).getPassword());
        final GoogleAuthenticatorKey key = gAuth.createCredentials(UserAuthCheckMiddleware.getAuthenticatedUser(request).getUsername());
        UserService.Google2F(UserAuthCheckMiddleware.getAuthenticatedUser(request),"Active",key.getKey());
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        String otpAuthURL = GoogleAuthenticatorQRGenerator.getOtpAuthTotpURL("jowncms", UserAuthCheckMiddleware.getAuthenticatedUser(request).getUsername(), key);
        BitMatrix bitMatrix = qrCodeWriter.encode(otpAuthURL, BarcodeFormat.QR_CODE, 200, 200);
        ServletOutputStream outputStream = response.getOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
        outputStream.close();
    }


    @GetMapping("/Profile/Deactive2AF")
    public String Deactive2AF(HttpServletRequest request,HttpServletResponse response) throws Exception
    {
        UserService.Google2F(UserAuthCheckMiddleware.getAuthenticatedUser(request),"Diactive","");
        SetAuthToken(response,request,UserAuthCheckMiddleware.getAuthenticatedUser(request).getUsername(),UserAuthCheckMiddleware.getAuthenticatedUser(request).getPassword());
        return "redirect:/User/Panel/Profile?message=Two-factor authentication has been successfully deactivated.";
    }



    /****************Set Auth Token Start****************/
    private void SetAuthToken(HttpServletResponse response,HttpServletRequest request,String username,String password) throws Exception
    {
        //Set Reload Auth Token
        users_tbl user_data = UserService.AdminLogin(username, password);
        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String json = ow.writeValueAsString(user_data);
        String Berar_Token = Encription.ENC(json);
        Cookie auth_c = new Cookie("auth",Berar_Token);
        auth_c.setPath("/Admin");
        response.addCookie(auth_c);
    }
    /****************Set Auth Token End****************/

}

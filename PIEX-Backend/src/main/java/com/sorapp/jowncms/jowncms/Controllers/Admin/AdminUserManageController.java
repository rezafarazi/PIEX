package com.sorapp.jowncms.jowncms.Controllers.Admin;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.sorapp.jowncms.jowncms.Service.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Middleware.AdminAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.*;
import com.sorapp.jowncms.jowncms.Concepts.IFileUpload;
import com.sorapp.jowncms.jowncms.Service.City.City_Service;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import com.sorapp.jowncms.jowncms.Service.Notification.Notification_Service;
import com.sorapp.jowncms.jowncms.Service.SMTP.Mail;
import com.sorapp.jowncms.jowncms.Service.UserType.UserType_Service;
import com.sorapp.jowncms.jowncms.Service.Users.Users_Service;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.warrenstrange.googleauth.GoogleAuthenticatorQRGenerator;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.util.List;


@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/Admin")
public class AdminUserManageController
{

    @Autowired
    EncriptService Encription;

    @Autowired
    Users_Service User_Services;

    @Autowired
    City_Service City_Services;

    @Autowired
    IFileUpload FileUploadRepo;

    @Autowired
    UserType_Service UserType_Services;

    @Autowired
    Notification_Service Notification_Services;

    @Autowired
    KYC_Service KYCService;

    @Autowired
    Mail MailSender;

    private final GoogleAuthenticator gAuth;


    /****************Profile Start****************/
    @RequestMapping("/Panel/Profile")
    public ModelAndView Profile(HttpServletRequest request)
    {
        users_tbl user = User_Services.GetUser(AdminAuthCheckMiddleware.user_data.getId());
        ModelAndView response=new ModelAndView();
        response.addObject("user_data",user);

        //Google Auth Start
        if(user.getGoogle_auth().length()==0)
        {
            response.addObject("google_auth", true);
        }
        else
        {
            response.addObject("google_auth", false);
        }
        //Google Auth End

        //Get All Cites
        response.addObject("Cites",City_Services.GetCites());

        response.setViewName("Admin/profile");
        return response;
    }

    @SneakyThrows
    @RequestMapping("/Panel/Profile/Active2F")
    public ModelAndView ProfileActive2F(HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ModelAndView responsee=new ModelAndView();
        responsee.addObject("title","Active 2AF");
        responsee.addObject("user_data",AdminAuthCheckMiddleware.user_data);

        responsee.addObject("qrcode","/Admin/Panel/Profile/Active2F/QRCODE");

        responsee.setViewName("Admin/active2f");

        return responsee;
    }

    @RequestMapping("/Panel/Profile/Active2F/QRCODE")
    public void GetActive2FQR(HttpServletRequest request,HttpServletResponse response) throws Exception
    {
        SetAuthToken(response,request,AdminAuthCheckMiddleware.user_data.getUsername(),AdminAuthCheckMiddleware.user_data.getPassword());
        final GoogleAuthenticatorKey key = gAuth.createCredentials(AdminAuthCheckMiddleware.user_data.getUsername());
        User_Services.Google2F(AdminAuthCheckMiddleware.user_data,"Active",key.getKey());
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        String otpAuthURL = GoogleAuthenticatorQRGenerator.getOtpAuthTotpURL("jowncms", AdminAuthCheckMiddleware.user_data.getUsername(), key);
        BitMatrix bitMatrix = qrCodeWriter.encode(otpAuthURL, BarcodeFormat.QR_CODE, 200, 200);
        ServletOutputStream outputStream = response.getOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
        outputStream.close();
    }

    @RequestMapping("/Panel/Profile/Diactive2F")
    public String ProfileDiactive2F(HttpServletRequest request,HttpServletResponse response) throws Exception
    {
        User_Services.Google2F(AdminAuthCheckMiddleware.user_data,"Diactive","");
        SetAuthToken(response,request,AdminAuthCheckMiddleware.user_data.getUsername(),AdminAuthCheckMiddleware.user_data.getPassword());
        return "redirect:/Admin/Panel/Profile";
    }

    @PostMapping("/Panel/Profile")
    public String ProfileSubmit(HttpServletRequest request, HttpServletResponse response, String username, String name, String family, String password, String email, String phone, String address, String city, String bio, MultipartFile profile_image) throws Exception
    {

        LocalDateTime datetime = LocalDateTime.now();
        String time=datetime.getYear()+"/"+datetime.getMonthValue()+"/"+datetime.getDayOfMonth()+" "+datetime.getHour()+":"+datetime.getMinute()+":"+datetime.getSecond();

        city_tbl cityi = City_Services.GetCity(Integer.parseInt(city));

        if(profile_image!=null)
        {
            file_tbl file = FileUploadRepo.UploadFile_Repo(profile_image);

            User_Services.UpdateUser(
                    AdminAuthCheckMiddleware.user_data.getId(),
                    name,
                    family,
                    username,
                    password,
                    phone,
                    email,
                    bio,
                    time,
                    AdminAuthCheckMiddleware.user_data.getUser_type(),
                    AdminAuthCheckMiddleware.user_data.getStatus(),
                    AdminAuthCheckMiddleware.user_data.getWebsite(),
                    address,
                    file,
                    cityi);
        }
        else
        {
            User_Services.UpdateUser(
                    AdminAuthCheckMiddleware.user_data.getId(),
                    name,
                    family,
                    username,
                    password,
                    phone,
                    email,
                    bio,
                    time,
                    AdminAuthCheckMiddleware.user_data.getUser_type(),
                    AdminAuthCheckMiddleware.user_data.getStatus(),
                    AdminAuthCheckMiddleware.user_data.getWebsite(),
                    address,
                    AdminAuthCheckMiddleware.user_data.getProfile_image_id(),
                    cityi);

        }

        SetAuthToken(response,request,username,password);

        return "redirect:/Admin/Panel/Profile";
    }
    /****************Profile End****************/






    /****************Usermanager Start****************/
    @RequestMapping("/Panel/UserManager")
    public ModelAndView UserManager(HttpServletRequest request)
    {
        ModelAndView response=new ModelAndView();
        response.setViewName("Admin/usermanager");
        response.addObject("user_data",AdminAuthCheckMiddleware.user_data);
        response.addObject("users",User_Services.GetAllUsers());
        return response;
    }


    @RequestMapping(value = "/Panel/UserManager",method = RequestMethod.POST)
    public ModelAndView UserManager(HttpServletRequest request,String SearchValue)
    {
        ModelAndView response=new ModelAndView();
        response.setViewName("Admin/usermanager");
        response.addObject("user_data",AdminAuthCheckMiddleware.user_data);
        response.addObject("users",User_Services.GetSeachUser(SearchValue));
        return response;
    }


    @RequestMapping(value = "/Panel/UserManager/New")
    public ModelAndView AddNewUser(HttpServletRequest request)
    {
        ModelAndView response=new ModelAndView();
        response.setViewName("Admin/useradd");
        response.addObject("user_data",AdminAuthCheckMiddleware.user_data);
        response.addObject("user_types",UserType_Services.GetAllUserType());
        response.addObject("Cites",City_Services.GetCites());
        return response;
    }


    @RequestMapping(value = "/Panel/UserManager/User/New/Done",method = RequestMethod.POST)
    public String AddNewUserDone(HttpServletRequest request,HttpServletResponse response,String username,String name,String family,String password,String email,String phone,String address,String city,MultipartFile profile_image,String bio,String user_type) throws Exception
    {
        LocalDateTime datetime = LocalDateTime.now();
        String time=datetime.getYear()+"/"+datetime.getMonthValue()+"/"+datetime.getDayOfMonth()+" "+datetime.getHour()+":"+datetime.getMinute()+":"+datetime.getSecond();

        city_tbl cityi = City_Services.GetCity(Integer.parseInt(city));
        userstype_tbl usertp=UserType_Services.GetUserTypeId(user_type);


        if(User_Services.GetCheckUserExist(username,email))
        {
            return "redirect:" + request.getHeader("referer")+"?message=Can not create new user with this username and email address.";
        }
        else
        {
//            file_tbl file = FileUploadRepo.UploadFile_Repo(profile_image);
//
//            User_Services.NewUser(
//                    name,
//                    family,
//                    username,
//                    password,
//                    "reza",
//                    phone,
//                    email,
//                    bio,
//                    time,
//                    user_type,
//                    "1",
//                    "",
//                    address,
//                    "",
//                    file,
//                    cityi,
//                    usertp
//            );


            if(username.length() > 20)
            {
                return "redirect:/Signup?message=Your username is too long. Please choose a shorter username.";
            }

            if(User_Services.GetCheckUserExist(username,email))
            {
                return "redirect:/Signup?message=Username or email already exists.";
            }


            //Get Add new User
            String LoginToken = User_Services.SignupUserFirstStepFromAdmin(username,password,email,
                    name,family,phone,address,
                    city,bio,user_type);


            return "redirect:" + request.getHeader("referer")+"?message=Create successfully.";
        }
    }


    @RequestMapping("/Panel/UserManager/User/{id}")
    public ModelAndView GetUserProfile(HttpServletRequest request,@PathVariable String id)
    {
        users_tbl user=User_Services.GetUser(Integer.parseInt(id));

        ModelAndView response=new ModelAndView();
        response.setViewName("Admin/useredit");
        response.addObject("user_data",AdminAuthCheckMiddleware.user_data);
        response.addObject("user_types",UserType_Services.GetAllUserType());
        response.addObject("edit_user_data",user);

        //Google Auth Start
        if(user.getGoogle_auth().length()==0)
        {
            response.addObject("google_auth", true);
        }
        else
        {
            response.addObject("google_auth", false);
        }
        //Google Auth End

        //Get All Cites
        response.addObject("Cites",City_Services.GetCites());

        return response;
    }



    @RequestMapping("/Panel/UserManager/User/DisableGoogleAuth/{id}")
    public String DisableGoogleAuth(HttpServletRequest request,HttpServletResponse response,@PathVariable String id) throws Exception
    {
        User_Services.Google2F(User_Services.GetUser(Integer.parseInt(id)),"Diactive","");
        return "redirect:/Admin/Panel/UserManager/User/"+id;
    }


    @RequestMapping("/Panel/UserManager/User/SendNotification/{id}")
    public ModelAndView SendNotification(HttpServletRequest request,@PathVariable String id) throws Exception
    {
        ModelAndView response=new ModelAndView();
        response.addObject("user_id",id);
        response.setViewName("Admin/sendnotification");
        return response;
    }


    @RequestMapping(value = "/Panel/UserManager/User/SendNotifications/Done",method = RequestMethod.POST)
    public String SendNotification(HttpServletRequest request , String user_id,String title,String content_text,String link) throws Exception
    {
        users_tbl user = User_Services.GetUser(Integer.parseInt(user_id));
        Notification_Services.NewNotification(title,content_text,link,AdminAuthCheckMiddleware.user_data.getUsername(),false,user);

        //Send email
        MailSender.SendSimpleEmail(user.getEmail(),title,content_text+"\n\r\nLog in to your PIEX account to see more.");

        return "redirect:" + request.getHeader("referer")+"?message=Notification sent successfully.";
    }


    @RequestMapping(value = "/Panel/UserManager/User/GetNotifications/{user_id}",method = RequestMethod.GET)
    public ModelAndView GetNotifications(HttpServletRequest request ,@PathVariable String user_id) throws Exception
    {
        List<notifications_tbl> notifications=Notification_Services.GetAllUserNotifications(Integer.parseInt(user_id));

        ModelAndView response=new ModelAndView();
        response.addObject("notifications",notifications);
        response.setViewName("Admin/notifications");
        return response;
    }


    @RequestMapping(value = "/Panel/UserManager/User/Edit/Done",method = RequestMethod.POST)
    public String EditUserProfile(HttpServletRequest request,HttpServletResponse response,String user_id,String username,String name,String family,String password,String email,String phone,String address,String city,String bio,MultipartFile profile_image,String user_type) throws Exception
    {

        users_tbl user_dt=User_Services.GetUser(Integer.parseInt(user_id));

        LocalDateTime datetime = LocalDateTime.now();
        String time=datetime.getYear()+"/"+datetime.getMonthValue()+"/"+datetime.getDayOfMonth()+" "+datetime.getHour()+":"+datetime.getMinute()+":"+datetime.getSecond();

        city_tbl cityi = City_Services.GetCity(Integer.parseInt(city));

        userstype_tbl usrtype= UserType_Services.GetUserType(Integer.parseInt(user_type));

        if(profile_image!=null)
        {
            file_tbl file = FileUploadRepo.UploadFile_Repo(profile_image);

            User_Services.UpdateUserByAdmin(
                    user_dt.getId(),
                    name,
                    family,
                    username,
                    password,
                    phone,
                    email,
                    bio,
                    time,
                    user_dt.getUser_type(),
                    user_dt.getStatus(),
                    user_dt.getWebsite(),
                    address,
                    file,
                    cityi,
                    usrtype);
        }
        else
        {
            User_Services.UpdateUserByAdmin(
                    user_dt.getId(),
                    name,
                    family,
                    username,
                    password,
                    phone,
                    email,
                    bio,
                    time,
                    user_dt.getUser_type(),
                    user_dt.getStatus(),
                    user_dt.getWebsite(),
                    address,
                    user_dt.getProfile_image_id(),
                    cityi,
                    usrtype);

        }


        return "redirect:/Admin/Panel/UserManager/User/"+user_dt.getId();
    }


    /****************Usermanager End****************/





    /****************KYC Start****************/
    @RequestMapping("/Panel/UserManager/User/KYC/{id}")
    public ModelAndView GetUserKYC(HttpServletRequest request,@PathVariable String id) throws Exception
    {
        ModelAndView response=new ModelAndView();

        //Get KYC Data
        kyc_tbl kyc = KYCService.GetKYCByUserId(Integer.parseInt(id));

        response.addObject("KYC",kyc);
        response.setViewName("Admin/kyc");
        return response;
    }


    @RequestMapping("/Panel/UserManager/User/KYC/Accept/{id}")
    public String GetUserAcceptKYC(HttpServletRequest request,@PathVariable String id) throws Exception
    {
        kyc_tbl kyc = KYCService.GetKYC(Integer.parseInt(id));
        try
        {
            //Get KYC Data
            kyc.setStatus("1");
            KYCService.UpdateKYC(kyc);

            return "redirect:/Admin/Panel/UserManager/User/KYC/"+kyc.getUser_id().getId()+"?message=KYC accepted.";
        }
        catch (Exception e)
        {
            System.err.println(e.getMessage());
            return "redirect:/Admin/Panel/UserManager/User/KYC/"+kyc.getUser_id().getId()+"?message=Unable to update the status of the submitted KYC.";
        }
    }

    @RequestMapping("/Panel/UserManager/User/KYC/Reject/{id}")
    public String GetUserRejectKYC(HttpServletRequest request,@PathVariable String id) throws Exception
    {
        kyc_tbl kyc = KYCService.GetKYC(Integer.parseInt(id));
        try
        {
            //Get KYC Data
            kyc.setStatus("3");
            KYCService.UpdateKYC(kyc);

            return "redirect:/Admin/Panel/UserManager/User/KYC/"+kyc.getUser_id().getId()+"?message=KYC rejected.";
        }
        catch (Exception e)
        {
            System.err.println(e.getMessage());
            return "redirect:/Admin/Panel/UserManager/User/KYC/"+kyc.getUser_id().getId()+"?message=Unable to update the status of the submitted KYC.";
        }
    }
    /****************KYC End****************/





    /****************Access Start****************/

    @RequestMapping(value = "/Panel/Groups")
    public ModelAndView Access(HttpServletRequest request)
    {
        ModelAndView response=new ModelAndView();
        response.setViewName("Admin/accesses");
        response.addObject("user_data",AdminAuthCheckMiddleware.user_data);
        response.addObject("ussertypes",UserType_Services.GetAllUserType());
        return response;
    }


    @RequestMapping(value = "/Panel/Groups/New",method = RequestMethod.POST)
    public String AccessNew(HttpServletRequest request,String title,String en_title)
    {
        UserType_Services.NewType(title,en_title);
        return "redirect:" + request.getHeader("referer");
    }


    @RequestMapping(value = "/Panel/Groups/Delete/{id}")
    public String AccessRemove(HttpServletRequest request,@PathVariable String id)
    {
        UserType_Services.RemoveType(Integer.parseInt(id));
        return "redirect:" + request.getHeader("referer");
    }

    /****************Access End****************/












    /****************Set Auth Token Start****************/
    private void SetAuthToken(HttpServletResponse response,HttpServletRequest request,String username,String password) throws Exception
    {
        //Set Reload Auth Token
        users_tbl user_data = User_Services.AdminLogin(username, password);
        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String json = ow.writeValueAsString(user_data);
        String Berar_Token = Encription.ENC(json);
        Cookie auth_c = new Cookie("auth",Berar_Token);
        auth_c.setPath("/Admin");
        response.addCookie(auth_c);
    }
    /****************Set Auth Token End****************/






}

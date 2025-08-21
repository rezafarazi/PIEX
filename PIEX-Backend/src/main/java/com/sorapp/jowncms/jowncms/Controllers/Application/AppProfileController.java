package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Middleware.AdminAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.Users.Users_Service;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.warrenstrange.googleauth.GoogleAuthenticatorQRGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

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

    private final GoogleAuthenticator gAuth;


    @GetMapping("/Profile")
    public ModelAndView Profile()
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Profile");

        //Get user profile data
        result.addObject("profile",UserService.GetUser(UserAuthCheckMiddleware.user_data.getId()));

        result.setViewName("Application/profile");
        return result;
    }


    @PostMapping("/Profile")
    public String ProfileChange(@RequestParam String name,@RequestParam String family,@RequestParam String phone,@RequestParam String newPassword,@RequestParam String rnewPassword)
    {
        //Check password and confirm password
        if(!newPassword.equals(rnewPassword))
        {
            return "redirect:/User/Panel/Profile?message=Your New Password and Confirm Password is not Equals.";
        }

        //Get update profile
        UserService.UpdateProfile(
                UserService.GetUser(UserAuthCheckMiddleware.user_data.getId()),
                name,family,phone,newPassword
        );

        return "redirect:/User/Panel/Profile?message=User Profile is updated now.";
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
        SetAuthToken(response,request, UserAuthCheckMiddleware.user_data.getUsername(),UserAuthCheckMiddleware.user_data.getPassword());
        final GoogleAuthenticatorKey key = gAuth.createCredentials(UserAuthCheckMiddleware.user_data.getUsername());
        UserService.Google2F(UserAuthCheckMiddleware.user_data,"Active",key.getKey());
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        String otpAuthURL = GoogleAuthenticatorQRGenerator.getOtpAuthTotpURL("jowncms", UserAuthCheckMiddleware.user_data.getUsername(), key);
        BitMatrix bitMatrix = qrCodeWriter.encode(otpAuthURL, BarcodeFormat.QR_CODE, 200, 200);
        ServletOutputStream outputStream = response.getOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
        outputStream.close();
    }


    @GetMapping("/Profile/Deactive2AF")
    public String Deactive2AF(HttpServletRequest request,HttpServletResponse response) throws Exception
    {
        UserService.Google2F(UserAuthCheckMiddleware.user_data,"Diactive","");
        SetAuthToken(response,request,UserAuthCheckMiddleware.user_data.getUsername(),UserAuthCheckMiddleware.user_data.getPassword());
        return "redirect:/User/Panel/Profile?message=Your 2AF Successfully Deactived";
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

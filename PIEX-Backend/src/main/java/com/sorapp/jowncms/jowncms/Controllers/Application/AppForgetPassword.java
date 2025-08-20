package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.UserVerify.UserVerify_Service;
import com.sorapp.jowncms.jowncms.Service.Users.Users_Service;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/")
public class AppForgetPassword
{

    @Autowired
    EncriptService Encription;

    @Autowired
    Users_Service User_Services;

    public static users_tbl user_data;

    private final GoogleAuthenticator gAuth;


    @GetMapping("/ForgetPassword")
    public ModelAndView ForgetPassword()
    {
        ModelAndView response=new ModelAndView();
        response.setViewName("Application/forgetpassword");
        return response;
    }


    @PostMapping("/ForgetPassword")
    public ModelAndView ForgetPasswordHandle(@RequestParam String email)
    {
        ModelAndView response=new ModelAndView();

        users_tbl UserData = User_Services.GetUserByEmail(email);

        if(UserData.getStatus().equals("5"))
        {
            response.setViewName("redirect:/ForgetPassword?messgae=User Deactived from Admin side");
            return response;
        }

        //Get Forgetpassword and generate verify code
        User_Services.ForgetPassword(email);

        response.addObject("contoken",UserData.getLogin_token());
        response.setViewName("Application/forgetpasswordverify");
        return response;
    }



    @PostMapping("/ForgetPassword/Done")
    public ModelAndView ForgetPasswordHandleVerify(HttpServletRequest request,@RequestParam String verify_code, @RequestParam String contoken, @RequestParam String n_password, @RequestParam String r_password)
    {
        ModelAndView response=new ModelAndView();

        users_tbl UserData = User_Services.LoginByToken(contoken);
        if(!n_password.equals(r_password))
        {
            response.addObject("contoken",UserData.getLogin_token());
            response.setViewName("Application/forgetpasswordverify?message=The input codes are not the same.");
            return response;
        }

        if(User_Services.ForgetPasswordVerifyAndRecovery(contoken,verify_code,n_password))
        {
            response.setViewName("redirect:/Login?message=The new password has been fully implemented.");
            return response;
        }
        else
        {
            response.setViewName("redirect:/Login?message=The input validation code is not valid. Please try again later.");
            return response;
        }
    }


}

package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.sorapp.jowncms.jowncms.Service.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.Users.Users_Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/")
public class AppSignupController
{

    @Autowired
    Users_Service UserService;

    @Autowired
    EncriptService Encription;


    @GetMapping("/Signup")
    public ModelAndView Signup(HttpServletRequest request)
    {
        ModelAndView response=new ModelAndView();

        if(CheckLogin(request))
        {
            response.setViewName("redirect:/User/Panel/Dashboard");
            return response;
        }

        response.addObject("title","PIEX | Signup");
        response.setViewName("Application/signup_step_1");

        return response;
    }


    @PostMapping("/Signup/Step/2")
    public ModelAndView SignupHandle(HttpServletRequest request, @RequestParam String username,@RequestParam String password,@RequestParam String email)
    {
        ModelAndView response=new ModelAndView();

        if(username.length() > 20)
        {
            response.setViewName("redirect:/Signup?message=Your username is too long. Please choose a shorter username.");
            return response;
        }

        if(UserService.GetCheckUserExist(username,email))
        {
            response.setViewName("redirect:/Signup?message=Username or email already exists.");
            return response;
        }

//        if(!email.toUpperCase().contains("@GMAIL.COM") || !email.toUpperCase().contains("@YAHOO.COM") || !email.toUpperCase().contains("@OUTLOOK.COM"))
//        {
//            response.setViewName("redirect:/Signup?message=Please enter a valid email address.");
//            return response;
//        }

        //Get Add new User
        String LoginToken = UserService.SignupUserFirstStep(username,password,email);

        response.addObject("contoken",LoginToken);
        response.addObject("title","PIEX | Signup Step 2");
        response.setViewName("Application/signup_step_2");
        return response;
    }


    @PostMapping("/Signup/Step/3")
    public ModelAndView SignupVerifyHandle(HttpServletRequest request, @RequestParam String contoken,@RequestParam String fname,@RequestParam String lname,@RequestParam String phone)
    {
        ModelAndView response=new ModelAndView();
        if(!UserService.GetCheckUserExist(contoken))
        {
            response.setViewName("redirect:/Signup?message=We encountered an issue during signup. Please try again.");
            return response;
        }

        //Get Update user data
        String LoginToken = UserService.SignupUserSecondStep(contoken,fname,lname,phone);
        response.addObject("contoken",LoginToken);

        response.addObject("title","PIEX | Step 3");
        response.setViewName("Application/signup_step_3");

        return response;
    }


    @PostMapping("/Signup/Verify")
    public String SignupVerifyHandleOver(HttpServletResponse response, HttpServletRequest request, @RequestParam String contoken, @RequestParam String verify_code) throws JsonProcessingException
    {
        //Check user exist
        if(!UserService.GetCheckUserExist(contoken))
        {
            return "redirect:/Signup?message=User does not exist.";
        }

        if(UserService.SignupUserThredStep(contoken,verify_code))
        {
            users_tbl user_data=UserService.LoginByToken(contoken);
            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(user_data);

            //Most Change This
//            String Berar_Token = Base64.getEncoder().encodeToString(json.getBytes());

            String Berar_Token = Encription.ENC(json);

//            response.addCookie(new Cookie("auth", Berar_Token));
            Cookie authcookie = new Cookie("auth", Berar_Token);
            authcookie.setPath("/");
            authcookie.setMaxAge(7 * 24 * 60 * 60);
            authcookie.setHttpOnly(true);
            authcookie.setSecure(true);
            response.addCookie(authcookie);

//            response.addCookie(new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash()));
            Cookie prpfilecookie = new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash());
            prpfilecookie.setPath("/");
            prpfilecookie.setMaxAge(7 * 24 * 60 * 60);
            prpfilecookie.setHttpOnly(true);
            prpfilecookie.setSecure(true);
            response.addCookie(prpfilecookie);

            return "redirect:/User/Panel/Dashboard";
        }
        else
        {
            return "redirect:/Signup?message=Verification code is incorrect.";
        }
    }



    public boolean CheckLogin(HttpServletRequest request)
    {
        Cookie[] cookies = request.getCookies();

        // Handle case where no cookies exist
        if (cookies == null) {
            return false;
        }

        for (Cookie cookie : cookies) {
            if (cookie.getName().equals("auth"))
            {
                if(!cookie.getValue().equals(""))
                    if(UserAuthCheckMiddleware.getAuthenticatedUser(request)!=null)
                        return true;
            }
        }

//        System.out.println("Auth is null");
        return false;
    }


}

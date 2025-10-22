package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.google.common.hash.Hashing;
import com.sorapp.jowncms.jowncms.Service.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import com.sorapp.jowncms.jowncms.Service.Users.Users_Service;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.sorapp.jowncms.jowncms.Models.*;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.nio.charset.StandardCharsets;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/")
public class AppLoginController
{

    @Autowired
    EncriptService Encription;

    @Autowired
    Users_Service User_Services;

    @Autowired
    KYC_Service KYCService;

    private final GoogleAuthenticator gAuth;




    /*************************Login Start**************************/
    @RequestMapping("/Login")
    public ModelAndView Login(HttpServletRequest request)
    {
        ModelAndView response=new ModelAndView();
        response.addObject("title","PIEX | Login");

        if(CheckLogin(request))
        {
            response.setViewName("redirect:/User/Panel/Dashboard");
            return response;
        }

        response.setViewName("Application/login");
        return response;
    }

    @PostMapping("/Login")
    public ModelAndView Login(@RequestParam(required = false) String rememberme,String username, String password, HttpServletResponse responsee, HttpServletRequest request)
    {
        users_tbl user_data;

        ModelAndView response=new ModelAndView();
        if(CheckLogin(request))
        {
            System.out.println("Login Error : @@@@");
            response.setViewName("redirect:/User/Panel/Dashboard");
            return response;
        }

        try
        {
            String pass = Hashing.sha256().hashString(password, StandardCharsets.UTF_8).toString();
            user_data = User_Services.UserLogin(username, pass);
            if (user_data != null)
            {
//                System.out.println("FOUND USER");
                if(!user_data.getUser_type().contains("USER"))
                {
                    response.setViewName("redirect:/Login");
                    return response;
                }
                else
                {
                    if (user_data.getGoogle_auth().equals(""))
                    {
                        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
                        String json = ow.writeValueAsString(user_data);

                        //Most Change This
                        //String Berar_Token = Base64.getEncoder().encodeToString(json.getBytes());

                        if(user_data.getStatus().equals("1"))
                        {
                            String Berar_Token = Encription.ENC(json);
//                            System.out.println("FOUND OK");
//                            responsee.addCookie(new Cookie("auth", Berar_Token));
//                            responsee.addCookie(new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash()));
                            //            response.addCookie(new Cookie("auth", Berar_Token));

                            if(rememberme != null && rememberme.equals("on"))
                            {
                                Cookie authcookie = new Cookie("auth", Berar_Token);
                                Cookie kyccookie;
                                kyc_tbl kyc_data=KYCService.GetKYCByUserId(user_data.getId());
                                if((kyc_data)!=null)
                                {
                                    if(kyc_data.getStatus().equals("1"))
                                    {
                                        kyccookie = new Cookie("kyc", "1");
                                    }
                                    else
                                    {
                                        kyccookie = new Cookie("kyc", "0");
                                    }
                                }
                                else
                                {
                                    kyccookie = new Cookie("kyc", "0");
                                }


                                authcookie.setPath("/");
                                authcookie.setMaxAge(7 * 24 * 60 * 60);
                                authcookie.setHttpOnly(true);
                                authcookie.setSecure(true);
                                responsee.addCookie(authcookie);

                                kyccookie.setPath("/");
                                kyccookie.setMaxAge(7 * 24 * 60 * 60);
                                kyccookie.setHttpOnly(true);
                                kyccookie.setSecure(true);
                                responsee.addCookie(kyccookie);
                            }
                            else
                            {
                                Cookie authcookie = new Cookie("auth", Berar_Token);
                                Cookie kyccookie;
                                kyc_tbl kyc_data=KYCService.GetKYCByUserId(user_data.getId());
                                if((kyc_data)!=null)
                                {
                                    if(kyc_data.getStatus().equals("1"))
                                    {
                                        kyccookie = new Cookie("kyc", "1");
                                    }
                                    else
                                    {
                                        kyccookie = new Cookie("kyc", "0");
                                    }
                                }
                                else
                                {
                                    kyccookie = new Cookie("kyc", "0");
                                }

                                authcookie.setPath("/");
                                authcookie.setMaxAge(60 * 60);
                                authcookie.setHttpOnly(true);
                                authcookie.setSecure(true);
                                responsee.addCookie(authcookie);

                                kyccookie.setPath("/");
                                kyccookie.setMaxAge(60 * 60);
                                kyccookie.setHttpOnly(true);
                                kyccookie.setSecure(true);
                                responsee.addCookie(kyccookie);
                            }

//            response.addCookie(new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash()));
                            Cookie prpfilecookie = new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash());
                            prpfilecookie.setPath("/");
                            prpfilecookie.setMaxAge(7 * 24 * 60 * 60);
                            prpfilecookie.setHttpOnly(true);
                            prpfilecookie.setSecure(true);
                            responsee.addCookie(prpfilecookie);


                            response.setViewName("redirect:/User/Panel/Dashboard");
                            return response;
                        }
                        else if(user_data.getStatus().equals("2"))
                        {
                            response.addObject("contoken",user_data.getLogin_token());
                            response.addObject("title","PIEX | Step 3");
                            response.setViewName("Application/signup_step_3");
                            return response;
                        }
                        else if(user_data.getStatus().equals("3"))
                        {
                            response.addObject("contoken",user_data.getLogin_token());
                            response.addObject("title","PIEX | Step 2");
                            response.setViewName("Application/signup_step_2");
                            return response;
                        }
                        else if(user_data.getStatus().equals("5"))
                        {
                            response.setViewName("redirect:/Login?message=User account is disabled.");
                            return response;
                        }
                        else
                        {
                            System.out.println("Login Error : ###########");
                            response.setViewName("redirect:/Login");
                            return response;
                        }
                    }
                    else
                    {
                        System.out.println("FOUND USER Auth2");
                        request.getSession().setAttribute("lgt", user_data.getLogin_token());
                        response.setViewName("redirect:/Login2AF");
                        return response;
                    }
                }
            }
            else
            {
                System.out.println("Login Error : ****************");
                response.setViewName("redirect:/Login");
                return response;
            }
        }
        catch (Exception e)
        {
            System.out.println("Login Error : "+e.getMessage());
            response.setViewName("redirect:/Login");
            return response;
        }
    }

    @RequestMapping("/Login2AF")
    public ModelAndView Login2AF(HttpServletRequest request)
    {
        ModelAndView response=new ModelAndView();

        if(CheckLogin(request))
        {
            response.setViewName("redirect:/User/Panel/Dashboard");
            return response;
        }

        response.addObject("title","PIEX | 2AF Login");
        response.setViewName("Application/auth2flogin");
        return response;
    }

    @PostMapping("/Login2F")
    public String Login2AFSubmit(HttpServletRequest request,HttpServletResponse response,@RequestParam String twofpass) throws Exception
    {
        users_tbl user_data;

        if(CheckLogin(request))
        {
            return "redirect:/User/Panel/Dashboard";
        }

        String Token=request.getSession().getAttribute("lgt").toString();
        user_data = User_Services.LoginByToken(Token);

        boolean auth_status = gAuth.authorize(user_data.getGoogle_auth(), Integer.parseInt(twofpass));

        if(auth_status)
        {
            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(user_data);

            String Berar_Token = Encription.ENC(json);

//            response.addCookie(new Cookie("auth", Berar_Token));
//            response.addCookie(new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash()));
            //            response.addCookie(new Cookie("auth", Berar_Token));
            Cookie authcookie = new Cookie("auth", Berar_Token);
            authcookie.setPath("/");
            authcookie.setMaxAge(7 * 24 * 60 * 60);
            authcookie.setHttpOnly(true);
            authcookie.setSecure(true);
            response.addCookie(authcookie);

            Cookie kyccookie;
            kyc_tbl kyc_data=KYCService.GetKYCByUserId(user_data.getId());
            if((kyc_data)!=null)
            {
                if(kyc_data.getStatus().equals("1"))
                {
                    kyccookie = new Cookie("kyc", "1");
                }
                else
                {
                    kyccookie = new Cookie("kyc", "0");
                }
            }
            else
            {
                kyccookie = new Cookie("kyc", "0");
            }
            kyccookie.setPath("/");
            kyccookie.setMaxAge(7 * 24 * 60 * 60);
            kyccookie.setHttpOnly(true);
            kyccookie.setSecure(true);
            response.addCookie(kyccookie);

//            response.addCookie(new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash()));
            Cookie prpfilecookie = new Cookie("profile_image", user_data.getProfile_image_id().getFile_hash());
            prpfilecookie.setPath("/");
            prpfilecookie.setMaxAge(7 * 24 * 60 * 60);
            prpfilecookie.setHttpOnly(true);
            prpfilecookie.setSecure(true);
            response.addCookie(prpfilecookie);


            request.getSession().setAttribute("lgt",null);
            return "redirect:/User/Panel/Dashboard";
        }
        else
        {
            request.getSession().setAttribute("lgt",null);
            return "redirect:/";
        }
    }
    /************************Login End**************************/







    @RequestMapping("/User/Panel/Logout")
    public String Logout(HttpServletResponse response, HttpServletRequest request) {
        // Clear the cookie properly
        Cookie authCookie = new Cookie("auth", null); // Use null instead of empty string
        authCookie.setPath("/");
        authCookie.setMaxAge(0);
        authCookie.setHttpOnly(true); // Add security flag if original had it
        response.addCookie(authCookie);

        // Clear static user data
//        UserAuthCheckMiddleware.user_data = null;

        // Invalidate session
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        return "redirect:/Login"; // Redirect to login page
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
//                    if(UserAuthCheckMiddleware.user_data!=null)
                    return true;
            }
        }

//        System.out.println("Auth is null");
        return false;
    }


}

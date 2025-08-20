package com.sorapp.jowncms.jowncms.Middleware;

import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class UserAuthCheckMiddleware implements HandlerInterceptor
{


    public static users_tbl user_data;


    //Check Log Variable
    private static final Logger LOGGER=LoggerFactory.getLogger(UserAuthCheckMiddleware.class);

    @Autowired
    EncriptService Encription;



    //Get Check Auth On Evry Request in /Admin/ Start
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException
    {
        try {
            Cookie[] cookies = request.getCookies();
            String auth = "";

            for (int i = 0; i < cookies.length; i++) {
                if (cookies[i].getName().equals("auth")) {
                    auth = cookies[i].getValue();
                }
            }

            if (!auth.toString().trim().equals("")) {
                try {
                    String json = Encription.DEC(auth);
                    users_tbl user = new users_tbl().FromJson(json);
                    if (user.getUser_type().contains("USER")) {
                        user_data = user;
                        return true;
                    }
                } catch (Exception e) {

                }
            }

            response.sendRedirect("/Login");
        }
        catch (Exception e)
        {

        }
        return false;
    }
    //Get Check Auth On Evry Request in /Admin/ End



}

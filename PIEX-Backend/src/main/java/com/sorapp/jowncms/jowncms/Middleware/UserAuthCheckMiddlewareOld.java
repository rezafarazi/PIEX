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
public class UserAuthCheckMiddlewareOld implements HandlerInterceptor
{


    public static users_tbl user_data;


    //Check Log Variable
    private static final Logger LOGGER=LoggerFactory.getLogger(UserAuthCheckMiddlewareOld.class);

    @Autowired
    EncriptService Encription;


    //Get Check Auth On Evry Request in /Admin/ Start
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        try {
            Cookie[] cookies = request.getCookies();
            String auth = null; // Use null instead of empty string

            if (cookies == null) {
                response.sendRedirect("/Login");
                return false;
            }

            // Find auth cookie
            for (Cookie cookie : cookies) {
                if ("auth".equals(cookie.getName())) {
                    auth = cookie.getValue();
//                    System.out.println("Auth cookie value: '" + auth + "'");
                    break;
                }
            }

            // Check if auth cookie exists and has a valid value
            if (auth != null && !auth.trim().isEmpty()) {
                try {
                    String json = Encription.DEC(auth);
                    users_tbl user = new users_tbl().FromJson(json);

                    if (user != null && user.getUser_type() != null && user.getUser_type().contains("USER")) {
                        user_data = user;
                        return true;
                    }
                } catch (Exception e) {
                    System.err.println("Error decrypting/parsing auth cookie: " + e.getMessage());
                    // Clear invalid cookie
                    clearInvalidAuthCookie(response);
                }
            }

        } catch (Exception e) {
            System.err.println("Error in auth middleware: " + e.getMessage());
        }

        // Clear user data and redirect
        user_data = null;
        response.sendRedirect("/Login");
        return false;
    }

    private void clearInvalidAuthCookie(HttpServletResponse response) {
        Cookie authCookie = new Cookie("auth", null);
        authCookie.setPath("/");
        authCookie.setMaxAge(0);
        response.addCookie(authCookie);
    }
    //Get Check Auth On Evry Request in /Admin/ End



}

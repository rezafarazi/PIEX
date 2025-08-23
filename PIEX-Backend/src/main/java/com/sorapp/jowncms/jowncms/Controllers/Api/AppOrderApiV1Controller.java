package com.sorapp.jowncms.jowncms.Controllers.Api;

import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class AppOrderApiV1Controller
{

    @Autowired
    EncriptService Encription;

    @PostMapping("GetAddNewOrder")
    public ResponseEntity<?> GetAddNewOrder(HttpServletRequest request, HttpServletResponse response,
                                            @RequestParam String currency_value,@RequestParam String currency_type)
    {
        //Get requests
        String AuthHeader=request.getHeader("auth");

        Map<String,String> result=new HashMap<>();

        if(currency_value==null || currency_type==null)
        {
            result.put("status","400");
            result.put("status_message","Bad Request.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }

        if(AuthHeader==null)
        {
            result.put("status","401");
            result.put("status_message","You Not Authrized.");
            return ResponseEntity.status(HttpStatus.NON_AUTHORITATIVE_INFORMATION).body(result);
        }

        //Get Auth user
        users_tbl USER=UserAuth(request);
        if(USER==null)
        {
            result.put("status","403");
            result.put("status_message","You Not Access to This Section.");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(result);
        }





        return ResponseEntity.status(HttpStatus.OK).body("Yes");
    }


    public users_tbl UserAuth(HttpServletRequest request)
    {
        try {
            Cookie[] cookies = request.getCookies();
            String auth = null; // Use null instead of empty string

            if (cookies == null) {
                return null;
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
                        return user;
                    }
                } catch (Exception e) {
                    System.err.println("Error decrypting/parsing auth cookie: " + e.getMessage());
                    return null;
                }
            }

        } catch (Exception e) {
            System.err.println("Error in auth middleware: " + e.getMessage());
        }

        return null;
    }

}

package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.notifications_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.Notification.Notification_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@ControllerAdvice
public class AppAdviceUserData
{

    @Autowired
    Notification_Service NotificationsService;


    @ModelAttribute
    public void AddUserPanelAttributes(Model model, HttpServletRequest request)
    {
        try {
            users_tbl USERDATA=UserAuthCheckMiddleware.getAuthenticatedUser(request);

            if (USERDATA != null) {

                model.addAttribute("user_data", USERDATA);

                List<notifications_tbl> notifications = NotificationsService.GetAllUserNotifications(USERDATA.getId());

                boolean have_notif = false;
                for (notifications_tbl notif : notifications) {
                    if (!notif.isSeen()) {
                        have_notif = true;
                        break;
                    }
                }

                String profile_image="";
                Cookie []Cookies = request.getCookies();
                for(int i=0;i<Cookies.length;i++)
                {
                    if(Cookies[i].getName().equals("profile_image"))
                    {
                        profile_image=Cookies[i].getValue();
                    }
                }

                model.addAttribute("profile_image", profile_image);
                model.addAttribute("user_notifications", notifications);
                model.addAttribute("user_have_notification", have_notif);


                //GetChck KYC
                model.addAttribute("kycstatus", (GetCookieValue(request,"kyc").equals("1")?true:false));

            }
        }
        catch (Exception e)
        {
            System.out.println("Error in invioce : "+e.getMessage());
        }
    }


    private String GetCookieValue(HttpServletRequest request,String name)
    {
        String result="";

        Cookie []Cookies=request.getCookies();
        for (Cookie coke : Cookies) {
            if(coke.getName().equals(name))
            {
                return coke.getValue();
            }
        }

        return "";
    }

}

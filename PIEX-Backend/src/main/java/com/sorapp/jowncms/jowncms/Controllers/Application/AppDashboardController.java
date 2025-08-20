package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Service.Notification.Notification_Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/User/Panel")
public class AppDashboardController
{

    @Autowired
    Notification_Service NotificationsService;


    @GetMapping("/Dashboard")
    public ModelAndView Dashboard()
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Dashboard");
        result.setViewName("Application/dashboard");
        return result;
    }


    @GetMapping("/Notifications")
    public ModelAndView Notifications()
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Notifications");
        result.setViewName("Application/notifications");

        //Get set seen all user notifications
        NotificationsService.SeenUserNotification(UserAuthCheckMiddleware.user_data.getId());

        return result;
    }


}

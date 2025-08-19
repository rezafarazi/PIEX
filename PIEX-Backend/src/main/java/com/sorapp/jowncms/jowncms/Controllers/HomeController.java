package com.sorapp.jowncms.jowncms.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/")
public class HomeController
{

    @GetMapping("/")
    public ModelAndView Home()
    {
        ModelAndView result=new ModelAndView();
        result.setViewName("Admin/Home/index");
        result.addObject("name","رضا");
        return result;
    }

}

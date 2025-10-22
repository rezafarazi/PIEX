package com.sorapp.jowncms.jowncms.Controllers.Error;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/Error")
@Controller
public class ErrorController
{


    @GetMapping("403")
    public String NoAccess()
    {
        return "/Error/403";
    }


    @GetMapping("404")
    public String NotFound()
    {
        return "/Error/404";
    }


    @GetMapping("405")
    public String MethodNotAllowed()
    {
        return "/Error/405";
    }


    @GetMapping("413")
    public String FileLarge()
    {
        return "/Error/413";
    }

    @GetMapping("500")
    public String InternalServer()
    {
        return "/Error/500";
    }


}

package com.sorapp.jowncms.jowncms.Controllers.Application;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@ControllerAdvice
public class AppAdviceMessage
{

    @ModelAttribute
    public void AddGlobalAttributes(@RequestParam(value = "message", required = false) String message,
                                    @RequestParam(value = "error", required = false) String error,
                                    @RequestParam(value = "success", required = false) String success,
                                    @RequestParam(value = "warning", required = false) String warning,
                                    Model model)
    {

        if (message != null && !message.trim().isEmpty()) {
            model.addAttribute("message", message);
        }
        if (error != null && !error.trim().isEmpty()) {
            model.addAttribute("error", error);
        }
        if (success != null && !success.trim().isEmpty()) {
            model.addAttribute("success", success);
        }
        if (warning != null && !warning.trim().isEmpty()) {
            model.addAttribute("warning", warning);
        }

    }

}

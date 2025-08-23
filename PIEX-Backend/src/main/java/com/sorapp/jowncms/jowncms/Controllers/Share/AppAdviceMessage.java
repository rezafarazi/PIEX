package com.sorapp.jowncms.jowncms.Controllers.Share;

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
            model.addAttribute("message", escapeHtml(message));
        }
        if (error != null && !error.trim().isEmpty()) {
            model.addAttribute("error", escapeHtml(error));
        }
        if (success != null && !success.trim().isEmpty()) {
            model.addAttribute("success", escapeHtml(success));
        }
        if (warning != null && !warning.trim().isEmpty()) {
            model.addAttribute("warning", escapeHtml(warning));
        }

    }


    private String escapeHtml(String input) {
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }

}

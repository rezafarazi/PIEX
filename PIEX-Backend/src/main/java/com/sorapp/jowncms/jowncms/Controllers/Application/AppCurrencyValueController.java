package com.sorapp.jowncms.jowncms.Controllers.Application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/User/Panel")
public class AppCurrencyValueController
{

    @GetMapping("/CurrencyValue")
    public ModelAndView CurrencyValue()
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Currency Value");



        result.setViewName("Application/currencyvalue");
        return result;
    }

}

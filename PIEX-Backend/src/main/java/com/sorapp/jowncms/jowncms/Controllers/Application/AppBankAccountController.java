package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Service.ExchangeAccount.ExchangeAccount_Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.websocket.server.PathParam;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/User/Panel")
public class AppBankAccountController
{


    @Autowired
    ExchangeAccount_Service ExchangeAccountService;


    @GetMapping("/BankAccount")
    public ModelAndView BankAccount(HttpServletRequest request)
    {
        ModelAndView result = new ModelAndView();

        result.addObject("title","PIEX | Bank Accounts");
        result.addObject("UserBankAccounts",ExchangeAccountService.GetUserBankAccounts(request));

        result.setViewName("Application/bankaccount");

        return result;
    }


    @GetMapping("/BankAccount/ChangeStatus/{id}")
    public String BankAccountChnageStatus(HttpServletRequest request, @PathVariable String id)
    {
        if(ExchangeAccountService.GetChangeAccountStatus(request,id))
        {
            return "redirect:/User/Panel/BankAccount?message=Change Bank Account Status Changed Successful.";
        }
        else
        {
            return "redirect:/User/Panel/BankAccount?message=You can not Change Account Status Yet.";
        }
    }

}

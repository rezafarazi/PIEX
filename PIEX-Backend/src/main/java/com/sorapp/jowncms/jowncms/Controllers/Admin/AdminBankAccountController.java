package com.sorapp.jowncms.jowncms.Controllers.Admin;

import com.sorapp.jowncms.jowncms.Middleware.AdminAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import com.sorapp.jowncms.jowncms.Service.ExchangeAccount.ExchangeAccount_Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/Admin/Panel")
public class AdminBankAccountController
{

    @Autowired
    ExchangeAccount_Service ExchangeAccountService;



    @GetMapping("/BankAccount")
    public ModelAndView BankAccount()
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Admin/bankaccount");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);

        return result;
    }



    @RequestMapping(value = "/BankAccount",method = RequestMethod.POST)
    public ModelAndView BankAccountResult(@RequestParam String search)
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Admin/bankaccountresult");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);

        result.addObject("UserBankAccounts",ExchangeAccountService.GetSearchAccountFromAdmin(search));

        return result;
    }


    @GetMapping("/BankAccount/{id}")
    public ModelAndView BankAccountDitales(@PathVariable String id)
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Admin/bankaccountditales");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);
        result.addObject("bankditales", ExchangeAccountService.GetAccountDataFromAdmin(id));

        return result;
    }






    @GetMapping("/BankAccount/InActiveFromAdmin/{id}")
    public String InActiveFromAdmin(@PathVariable String id)
    {
        ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"InactiveFromAdmin");
        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Opration is Successfully.";
    }

    @GetMapping("/BankAccount/InActive/{id}")
    public String InActive(@PathVariable String id)
    {
        ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"Inactive");
        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Opration is Successfully.";
    }

    @GetMapping("/BankAccount/Active/{id}")
    public String Active(@PathVariable String id)
    {
        ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"Active");
        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Opration is Successfully.";
    }

}

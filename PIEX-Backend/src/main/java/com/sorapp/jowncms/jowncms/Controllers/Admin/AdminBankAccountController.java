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

import javax.servlet.http.HttpServletRequest;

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

        result.setViewName("Admin/bankaccountresult");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);

        result.addObject("UserBankAccounts",ExchangeAccountService.GetWaitForCheckAccountsFromAdmin());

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


    @RequestMapping(value = "/BankAccount/ChnageBalance",method = RequestMethod.POST)
    public String BankAccountResult(HttpServletRequest request, @RequestParam String account_id, @RequestParam String balance)
    {
        //Get changeing
        boolean result=ExchangeAccountService.GetChangeBalance(request,Integer.parseInt(account_id),Float.parseFloat(balance));

        if(result)
        {
            return "redirect:/Admin/Panel/BankAccount/" + account_id + "?message=Operation completed successfully.";
        }
        else
        {
            return "redirect:/Admin/Panel/BankAccount/" + account_id + "?message=Unable to change account balance.";
        }
    }




    @GetMapping("/BankAccount/InActiveFromAdmin/{id}")
    public String InActiveFromAdmin(@PathVariable String id)
    {
        ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"InactiveFromAdmin");
        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Operation completed successfully.";
    }

    @GetMapping("/BankAccount/InActive/{id}")
    public String InActive(@PathVariable String id)
    {
        ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"Inactive");
        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Operation completed successfully.";
    }

    @GetMapping("/BankAccount/Active/{id}")
    public String Active(@PathVariable String id)
    {
        ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"Active");
        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Operation completed successfully.";
    }


//    @GetMapping("/BankAccount/Check/{id}")
//    public String CheckAccount(@PathVariable String id)
//    {
//        boolean result = ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"Check");
//        if (result)
//        {
//            return "redirect:/Admin/Panel/BankAccount/" + id + "?message=Operation completed successfully.";
//        }
//        else
//        {
//            return "redirect:/Admin/Panel/BankAccount/" + id + "?message=Error When Submit Check.";
//        }
//    }
//
//    @GetMapping("/BankAccount/Reject/{id}")
//    public String RejectAccount(@PathVariable String id)
//    {
//        ExchangeAccountService.GetChangeStatus(Long.parseLong(id),"Reject");
//        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Operation completed successfully.";
//    }


    @GetMapping("/BankAccount/Check/{id}/{receipt}")
    public String CheckAccount(@PathVariable String id,@PathVariable String receipt)
    {
        boolean result = ExchangeAccountService.GetChangeStatus(Long.parseLong(id),receipt,"Check");
        if (result)
        {
            return "redirect:/Admin/Panel/BankAccount/" + id + "?message=Operation completed successfully.";
        }
        else
        {
            return "redirect:/Admin/Panel/BankAccount/" + id + "?message=Error When Submit Check.";
        }
    }

    @GetMapping("/BankAccount/Reject/{id}/{receipt}")
    public String RejectAccount(@PathVariable String id,@PathVariable String receipt)
    {
        boolean result = ExchangeAccountService.GetChangeStatus(Long.parseLong(id),receipt,"Reject");
        return "redirect:/Admin/Panel/BankAccount/"+id+"?message=Operation completed successfully.";
    }


}

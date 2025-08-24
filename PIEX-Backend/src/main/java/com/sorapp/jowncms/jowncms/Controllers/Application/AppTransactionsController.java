package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.exchange_transactions_tbl;
import com.sorapp.jowncms.jowncms.Service.ExchangeTransaction.ExchangeTransaction_Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/User/Panel")
public class AppTransactionsController
{

    @Autowired
    ExchangeTransaction_Service ExchangeService;

    @GetMapping("/Transactions")
    public ModelAndView Transactions(HttpServletRequest request)
    {
        ModelAndView result=new ModelAndView();
        result.setViewName("Application/transactions");

        //Get transactions
        List<exchange_transactions_tbl> exchanges=ExchangeService.GetTransactionsFromUserSide(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId());
        result.addObject("Exchanges",exchanges);

        result.addObject("title","PIEX | Transactions");

        return result;
    }


}

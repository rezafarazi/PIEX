package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Concepts.ICurrencies;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.ExchangeCurrencyHistory.ExchangeCurrencyHistory_Service;
import com.sorapp.jowncms.jowncms.Service.ExchangeTransaction.ExchangeTransaction_Service;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import com.sorapp.jowncms.jowncms.Service.Notification.Notification_Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/User/Panel")
public class AppDashboardController
{

    @Autowired
    Notification_Service NotificationsService;

    @Autowired
    ExchangeCurrencyHistory_Service ExchangeCurrencyHistoryService;

    @Autowired
    KYC_Service KYCService;

    @Autowired
    ExchangeOrders_Repo ExchangeOrderRepo;

    @Autowired
    ExchangeTransaction_Service ExchangeTransactionService;


    @GetMapping("/Dashboard")
    public ModelAndView Dashboard(HttpServletRequest request)
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Dashboard");

        //Get Currency Exchange History
        if(ExchangeCurrencyHistory_Service.CurrencyList==null)
        {
            ExchangeCurrencyHistory_Service.CurrencyList=ExchangeCurrencyHistoryService.GetLatestCurrencyData();
        }

        //Get Currency to CurrencyConcept
        ICurrencies CurrencyData=new ICurrencies(ExchangeCurrencyHistoryService.GetLatestCurrencyData().getCurrency().toString());
        result.addObject("CurrencyExchangeSell", CurrencyData);


        //Get Latest 4 Orders
        result.addObject("Orders", ExchangeOrderRepo.Get4LatestUserOrders(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()));


        //Get Latest 4 Transactions
        result.addObject("Transactions", ExchangeTransactionService.GetTransactions4LatestFromUserSide(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()));


        //Get KYC Data
        String KYC_Status = KYCService.GetKYCByUserId(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()).getStatus();
        result.addObject("KYCStatus", KYC_Status);
        if(KYC_Status.equals("0"))
            result.addObject("message", "Your Most Upload KYC in Profile.");
        else if(KYC_Status.equals("3"))
            result.addObject("message", "Your KYC Rejected From Admin.");

        result.setViewName("Application/dashboard");
        return result;
    }


    @GetMapping("/Notifications")
    public ModelAndView Notifications(HttpServletRequest request)
    {
        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Notifications");
        result.setViewName("Application/notifications");

        //Get set seen all user notifications
        NotificationsService.SeenUserNotification(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId());

        return result;
    }


}

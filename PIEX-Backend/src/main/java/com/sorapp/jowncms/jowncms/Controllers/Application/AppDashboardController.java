package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.APISettings.CurreneciesModel;
import com.sorapp.jowncms.jowncms.Concepts.ICurrencies;
import com.sorapp.jowncms.jowncms.DTO.ExchnageBankAccountDTO;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.ExchangeAccount.ExchangeAccount_Service;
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
import java.util.Map;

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

    @Autowired
    ExchangeAccount_Service AccountService;


    @GetMapping("/Dashboard")
    public ModelAndView Dashboard(HttpServletRequest request)
    {
        users_tbl UserData=UserAuthCheckMiddleware.getAuthenticatedUser(request);

        ModelAndView result=new ModelAndView();
        result.addObject("title","PIEX | Dashboard");

        //Get Currency Exchange History
        if(ExchangeCurrencyHistory_Service.CurrencyList==null)
        {
            ExchangeCurrencyHistory_Service.CurrencyList=ExchangeCurrencyHistoryService.GetLatestCurrencyData();
        }

        //Get Currency to CurrencyConcept
        CurreneciesModel CurrencyData=new CurreneciesModel(ExchangeCurrencyHistoryService.GetLatestCurrencyData().getSecondarycurrency().toString());
        result.addObject("CurrencyExchangeSell", CurrencyData);


        //Get Latest 4 Orders
        result.addObject("Orders", ExchangeOrderRepo.Get4LatestUserOrders(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()));


        //Get Latest 4 Transactions
        result.addObject("Transactions", ExchangeTransactionService.GetTransactions4LatestFromUserSide(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId()));


        // Financial data for dashboard cards (in CAD)
        String currencyType = "CAD"; // Using Canadian Dollar as specified
        Float totalBalance = AccountService.GetTotalBalanceByUserAndCurrency(request, currencyType);
        Float creditInUse = AccountService.calculateCreditInUse(UserData.getId()); // To be implemented
        Float availableCredit = totalBalance != null && creditInUse != null ? totalBalance - creditInUse : 0.0f;

        // Calculate percentage changes (to be implemented)
        Map<String, String> balanceChanges = AccountService.calculateBalanceChange(request, currencyType);

        // Card 1: Credit Balance
        result.addObject("creditBalance", String.format("%.2f", totalBalance != null ? totalBalance : 0.0f));
        result.addObject("creditInUse", String.format("%.2f", creditInUse != null ? creditInUse : 0.0f));
        result.addObject("availableCredit", String.format("%.2f", availableCredit));

        // Card 2: Total Credit
        result.addObject("totalCredit", String.format("%.2f", totalBalance != null ? totalBalance : 0.0f));

        // Card 3: Credit in Use
        result.addObject("creditInUseAmount", String.format("%.2f", creditInUse != null ? creditInUse : 0.0f));
        result.addObject("creditInUseChange", balanceChanges.getOrDefault("changePercent", "0.00"));
        result.addObject("creditInUseSinceLastMonth", balanceChanges.getOrDefault("sinceLastMonthPercent", "0.00"));

        // Card 4: Available Credit
        result.addObject("availableCreditAmount", String.format("%.2f", availableCredit));
        result.addObject("availableCreditChange", balanceChanges.getOrDefault("changePercent", "0.00"));
        result.addObject("availableCreditSinceLastMonth", balanceChanges.getOrDefault("sinceLastMonthPercent", "0.00"));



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

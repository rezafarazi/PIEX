package com.sorapp.jowncms.jowncms.Controllers.Admin;

import com.sorapp.jowncms.jowncms.Middleware.AdminAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.ExchangeOrders.ExchangeOrders_Service;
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
@RequestMapping("/Admin")
public class AdminExchangeOrdersController
{

    @Autowired
    ExchangeOrders_Service ExchangeOrderService;

    @Autowired
    ExchangeOrders_Repo ExchangeOrderRepo;


    @GetMapping("/Panel/ExchangeOrders")
    public ModelAndView ExchangeOrders()
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Admin/exchangeorderresult");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);

        result.addObject("UserExchangeOrdersResult",ExchangeOrderRepo.GetPendingList());

        return result;
    }



    @RequestMapping(value = "/Panel/ExchangeOrders",method = RequestMethod.POST)
    public ModelAndView ExchangeOrdersResult(@RequestParam String search)
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Admin/exchangeorderresult");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);

        result.addObject("UserExchangeOrdersResult",ExchangeOrderService.GetSearch(search));

        return result;
    }


    @GetMapping("/Panel/ExchangeOrders/{id}")
    public ModelAndView BankAccountDitales(@PathVariable String id)
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Admin/exchangeorderditales");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);
        result.addObject("order", ExchangeOrderRepo.GetOrder(Long.parseLong(id)));

        return result;
    }



    @GetMapping("/Panel/ExchangeOrders/Comission/{id}")
    public ModelAndView ExchangeOrderComission(@PathVariable String id)
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Admin/exchangeordercomission");
        result.addObject("user_data", AdminAuthCheckMiddleware.user_data);
        result.addObject("order", ExchangeOrderRepo.GetOrder(Long.parseLong(id)));
        result.addObject("order_id", id);

        return result;
    }


    @PostMapping("/Panel/ExchangeOrders/ChangeCommision")
    public String ComissionChnage(HttpServletRequest request,@RequestParam String order_id,@RequestParam String comission)
    {
        boolean result = ExchangeOrderService.ChangeCommissionValue(request,Long.parseLong(order_id),Float.parseFloat(comission));

        if(result)
        {
            return "redirect:/Admin/Panel/ExchangeOrders/Comission/"+order_id+"?message=Commission updated successfully.";
        }
        else
        {
            return "redirect:/Admin/Panel/ExchangeOrders/Comission/"+order_id+"?message=Unable to update commission for this order.";
        }
    }



    @GetMapping("/Panel/ExchangeOrders/CancelByAdmin/{order_id}")
    public String BankAccountCancelByAdmin(HttpServletRequest request, @PathVariable String order_id)
    {
        System.out.println("Get cancel");
        boolean OprationStatus = ExchangeOrderService.GetCancelOrderFromAdmin(request,order_id);

        if(OprationStatus)
            return "redirect:/Admin/Panel/ExchangeOrders/"+order_id+"?message=Order cancelled by admin.";
        else
            return "redirect:/Admin/Panel/ExchangeOrders/"+order_id+"?message=Unable to cancel the order by admin.";
    }


    @GetMapping("/Panel/ExchangeOrders/Over/{order_id}")
    public String BankAccountOverByAdmin(HttpServletRequest request, @PathVariable String order_id)
    {
        boolean OprationStatus = ExchangeOrderService.GetCancelOrderOverFromAdmin(request,order_id);

        if(OprationStatus)
            return "redirect:/Admin/Panel/ExchangeOrders/"+order_id+"?message=Order closed successfully by admin.";
        else
            return "redirect:/Admin/Panel/ExchangeOrders/"+order_id+"?message=Unable to close the order by admin.";
    }

}

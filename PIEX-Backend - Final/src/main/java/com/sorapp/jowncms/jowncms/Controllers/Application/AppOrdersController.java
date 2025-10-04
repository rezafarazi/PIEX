package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_tbl;
import com.sorapp.jowncms.jowncms.Repository.ExchangeAccount_Repo;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.ExchangeOrders.ExchangeOrders_Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/User/Panel")
public class AppOrdersController
{

    @Autowired
    ExchangeOrders_Repo ExchangeOrdersRepo;


    @GetMapping("/ExchangeOrders")
    public ModelAndView ExchangeOrders(HttpServletRequest request)
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Application/orders");
        List<exchange_orders_tbl> Orders = ExchangeOrdersRepo.GetOrders(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId());

        result.addObject("Orders",Orders);
        result.addObject("title","PIEX | Orders");

        System.out.println("OK");

        return result;
    }


}

package com.sorapp.jowncms.jowncms.Service.ExchangeOrders;

import com.sorapp.jowncms.jowncms.Middleware.UserAuthApiCheckMiddleware;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Repository.ExchangeAccount_Repo;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;
import com.sorapp.jowncms.jowncms.Service.ExchangeCurrencyHistory.ExchangeCurrencyHistory_Service;
import org.aspectj.weaver.ast.Or;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;

@Component
public class ExchangeOrders_Service
{

    @Autowired
    ExchangeOrders_Repo ExchangeOrderRepo;

    @Autowired
    ExchangeAccount_Repo ExchangeAccountRepo;

    @Autowired
    ExchangeCurrencyHistory_Service History;


    public boolean AddNewOrder(HttpServletRequest request, String currency_value, String currency_type, String currency_account_name)
    {
        try
        {
            //Get User Data
            users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);

            //Get account
            exchange_account_tbl account = ExchangeAccountRepo.GetExchangeAccountById(Long.parseLong(currency_account_name));

            //Get value when sell
            String ValueWhenSell="";
            if(!currency_type.equals("IRR"))
            {
                JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
                float ValueCurrencyWhenSell=Float.parseFloat(ValueWhenSellData.get("IRR").toString());
                float ValueUserHave=Float.parseFloat(currency_value);
                ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave)+"";
            }
            else
            {
                JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
                float ValueCurrencyWhenSell=Float.parseFloat(ValueWhenSellData.get(currency_type).toString());
                float ValueUserHave=Float.parseFloat(currency_value);
                ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave)+"";

            }

            exchange_orders_tbl NOrder = new exchange_orders_tbl("Sell", currency_type, Float.parseFloat(currency_value),
                    "Pending", DateTime.GetCurrentDateTime(), DateTime.GetCurrentDateTime(), UserData,account,ValueWhenSell,false);


            ExchangeOrderRepo.AddNewOrder(NOrder);

            return true;
        }
        catch (Exception e)
        {
            System.out.println("Error When submit Order : "+e.getMessage());
        }
        return false;
    }


    public boolean GetCancelOrder(HttpServletRequest request,String OrderId)
    {
        try
        {
            //Get User Data
            users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);

            //Get order
            exchange_orders_tbl Order = ExchangeOrderRepo.GetOrder(Long.parseLong(OrderId));

            if(Order.getUser_id().getId()==UserData.getId())
            {
                Order.setPayment_status("Cancel");

                //Get submit
                ExchangeOrderRepo.UpdateOrder(Order);

                return true;
            }
        }
        catch (Exception e)
        {
            System.out.println("Error When Cancel Order : "+e.getMessage());
        }
        return false;
    }

}

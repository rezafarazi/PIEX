package com.sorapp.jowncms.jowncms.Controllers.Api;

import com.sorapp.jowncms.jowncms.Service.ExchangeOrders.ExchangeOrders_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class AppOrderApiV1Controller
{

    @Autowired
    ExchangeOrders_Service ExchangeOrdersService;

    @PostMapping("/GetAddNewOrderByImage")
    public ResponseEntity<?> GetAddNewOrder(HttpServletRequest request, HttpServletResponse response,@RequestParam String opration,
                                            @RequestParam String currency_value, @RequestParam String currency_type,
                                            @RequestParam String currency_account_name, MultipartFile receiptimage,
                                            @RequestParam String mostpay_cad, @RequestParam String mostpay_irr)
    {

        //Get add new user
        boolean result = ExchangeOrdersService.AddNewOrder(request,opration,currency_value,currency_type,currency_account_name,receiptimage,"",mostpay_cad,mostpay_irr);

        if(result)
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","200");
            Result.put("status_message","OK");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }
        else
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","500");
            Result.put("status_message","Unable to add a new account.");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }

    }



    @PostMapping("/GetAddNewOrder")
    public ResponseEntity<?> GetAddNewOrder(HttpServletRequest request, HttpServletResponse response,@RequestParam String opration,
                                            @RequestParam String currency_value, @RequestParam String currency_type,
                                            @RequestParam String currency_account_name, String receiptnumber,
                                            @RequestParam String mostpay_cad, @RequestParam String mostpay_irr)
    {
        //Get add new user
        boolean result = ExchangeOrdersService.AddNewOrder(request,opration,currency_value,currency_type,currency_account_name,null,receiptnumber,mostpay_cad,mostpay_irr);

        if(result)
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","200");
            Result.put("status_message","OK");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }
        else
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","500");
            Result.put("status_message","Unable to add a new account.");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }

    }


    @PostMapping("/GetTakeOrder")
    public ResponseEntity<?> GetTakeOrder(HttpServletRequest request, HttpServletResponse response,
                                          @RequestParam String order_id,@RequestParam String take_value,@RequestParam String account_id)
    {

        //Get add new user
        boolean result = ExchangeOrdersService.GetTackOrder(request,Long.parseLong(order_id),Long.parseLong(account_id),take_value);

        if(result)
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","200");
            Result.put("status_message","OK");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }
        else
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","500");
            Result.put("status_message","Unable to add a new account.");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }
    }



    @PostMapping("/GetTakeOrderByReceipt")
    public ResponseEntity<?> GetTakeOrderByReceipt(HttpServletRequest request, HttpServletResponse response,
                                          @RequestParam String order_id,@RequestParam String account_id,@RequestParam String receipt_code)
    {

        System.out.println("Take");
        //Get add new user
        boolean result = ExchangeOrdersService.GetTackOrderReceipt(request,Long.parseLong(order_id),Long.parseLong(account_id),receipt_code);

        if(result)
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","200");
            Result.put("status_message","OK");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }
        else
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","500");
            Result.put("status_message","Unable to add a new account.");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }
    }

}

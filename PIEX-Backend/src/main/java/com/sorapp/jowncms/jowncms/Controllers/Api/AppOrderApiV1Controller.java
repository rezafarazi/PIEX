package com.sorapp.jowncms.jowncms.Controllers.Api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sorapp.jowncms.jowncms.DTO.ExchnageBankAccountDTO;
import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.ExchangeOrders.ExchangeOrders_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class AppOrderApiV1Controller
{

    @Autowired
    ExchangeOrders_Service ExchangeOrdersService;

    @PostMapping("/GetAddNewOrEditBankAccount")
    public ResponseEntity<?> GetAddNewOrder(HttpServletRequest request, HttpServletResponse response,
                                            @RequestParam String currency_value,@RequestParam String currency_type,@RequestParam String currency_account_name)
    {

        //Get add new user
        boolean result = ExchangeOrdersService.AddNewOrder(request,currency_value,currency_type,currency_account_name);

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
            Result.put("status_message","We can not insert new account.");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }

    }


}

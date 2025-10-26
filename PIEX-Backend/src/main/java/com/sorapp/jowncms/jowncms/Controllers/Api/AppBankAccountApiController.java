package com.sorapp.jowncms.jowncms.Controllers.Api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sorapp.jowncms.jowncms.DTO.ExchnageBankAccountDTO;
import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import com.sorapp.jowncms.jowncms.Service.ExchangeAccount.ExchangeAccount_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class AppBankAccountApiController
{

    @Autowired
    ExchangeAccount_Service ExchangeAccountService;


    @PostMapping("GetAddNewBankAccount")
    public ResponseEntity<?> GetAddNewBankAccount(HttpServletRequest request, HttpServletResponse response,
                                            @RequestParam String account_title,@RequestParam String account_e_transfer,
                                            @RequestParam String account_shaba,@RequestParam String account_location,
                                            @RequestParam String aacount_user_name,@RequestParam String account_status,
                                            @RequestParam String account_currency_type,@RequestParam String account_b) throws Exception
    {

        //Get add new user
        exchange_account_tbl result = ExchangeAccountService.AddNewExchangeAccount(request, account_title, account_e_transfer, account_shaba, account_location, aacount_user_name, "WaitForAdminCheck", account_currency_type, account_b);

        if(result!=null)
        {
            ObjectMapper objectMapper = new ObjectMapper();
            String BankAccountData = objectMapper.writeValueAsString(new ExchnageBankAccountDTO(result));

            Map<String,String> Result=new HashMap<>();
            Result.put("status","200");
            Result.put("status_message","OK");
            Result.put("data",BankAccountData);
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }
        else
        {
            Map<String,String> Result=new HashMap<>();
            Result.put("status","500");
            Result.put("status_message","Unable to add a new account. Please check your KYC status.");
            return ResponseEntity.status(HttpStatus.OK).body(Result);
        }

    }


    @PostMapping("GetUpdateBankAccount")
    public ResponseEntity<?> GetUpdateBankAccount(HttpServletRequest request, HttpServletResponse response,@RequestParam String id,
                                            @RequestParam String account_title,@RequestParam String account_number,
                                            @RequestParam String account_clear_code,@RequestParam String account_location,
                                            @RequestParam String aacount_user_name,@RequestParam String account_status,
                                            @RequestParam String account_currency_type,@RequestParam String account_balace)
    {

        //Get add new user
        boolean result = ExchangeAccountService.GetUpdateAccount(request,Long.parseLong(id),account_title,account_number,account_clear_code,account_location,aacount_user_name,account_status,account_currency_type,account_balace);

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



    @PostMapping("GetUpdateBankAccountDitales")
    public ResponseEntity<?> GetUpdateBankAccountDitales(HttpServletRequest request, HttpServletResponse response,@RequestParam String id,
                                                         @RequestParam String account_title,@RequestParam String account_e_transfer,
                                                         @RequestParam String account_shaba,@RequestParam String account_username)
    {

        //Get add new user
        boolean result = ExchangeAccountService.GetUpdateAccountDitales(request,Long.parseLong(id),account_title,account_e_transfer,account_shaba,account_username);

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



    @PostMapping("GetUpdateBankAccountBalance")
    public ResponseEntity<?> GetAddNewOrder(HttpServletRequest request, HttpServletResponse response,
                                            @RequestParam String id,@RequestParam String account_balace)
    {

        //Get add new user
        boolean result = ExchangeAccountService.GetUpdateAccountBalance(request,Long.parseLong(id),account_balace);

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


    @GetMapping("/GetBankAccountData/{account_id}")
    public ResponseEntity<?> GetBankAccountData(HttpServletRequest request ,@PathVariable String account_id) throws Exception
    {
        exchange_account_tbl GetData = ExchangeAccountService.GetAccountData(request,account_id);

        if(GetData!=null)
        {
            ExchnageBankAccountDTO result =new ExchnageBankAccountDTO(
                    GetData.getId(),GetData.getAccount_title(),GetData.getE_transfer(),GetData.getShaba(),GetData.getAccount_location(),GetData.getAccount_user_name(),GetData.getAccount_status(),GetData.getAccount_submit_datetime(),GetData.getAccount_currency_type(),GetData.getAccount_last_edit_datetime(), GetData.getAccount_balance()
            );

            ObjectMapper objectMapper = new ObjectMapper();
            String BankAccountData = objectMapper.writeValueAsString(result);

            Map<String,String> Result=new HashMap<>();
            Result.put("status","200");
            Result.put("status_message","OK");
            Result.put("data",BankAccountData);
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



    @GetMapping("/GetMyBankAccountData")
    public ResponseEntity<?> GetBankAccountData(HttpServletRequest request) throws Exception
    {
        List<ExchnageBankAccountDTO> result = ExchangeAccountService.GetMyAccountData(request);

        if(result!=null)
        {
            ObjectMapper objectMapper = new ObjectMapper();
            String BankAccountData = objectMapper.writeValueAsString(result);

            Map<String,String> Result=new HashMap<>();
            Result.put("status","200");
            Result.put("status_message","OK");
            Result.put("data",BankAccountData);
//            System.out.println(BankAccountData);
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


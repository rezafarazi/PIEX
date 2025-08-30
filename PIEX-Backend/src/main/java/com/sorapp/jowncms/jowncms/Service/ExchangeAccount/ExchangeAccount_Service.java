package com.sorapp.jowncms.jowncms.Service.ExchangeAccount;

import com.sorapp.jowncms.jowncms.Concepts.IExchangeTransaction;
import com.sorapp.jowncms.jowncms.DTO.ExchnageBankAccountDTO;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthApiCheckMiddleware;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import com.sorapp.jowncms.jowncms.Concepts.IExchangeAccount;
import com.sorapp.jowncms.jowncms.Models.kyc_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Repository.ExchangeAccount_Repo;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

@Component
public class ExchangeAccount_Service
{

    @Autowired
    ExchangeAccount_Repo ExchangeAccount;

    @Autowired
    KYC_Service KYC;


    public boolean AddNewExchangeAccount(HttpServletRequest request,String account_title, String account_number,String account_clear_code, String account_location,String aacount_user_name, String account_status,String account_currency_type, String account_balace)
    {
        try {

            //Get user data
            users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);

            if(UserData!=null)
            {
                //Get KYC
                kyc_tbl KYCData = KYC.GetKYCByUserId(UserData.getId());

                if(KYCData.getStatus().equals("1"))
                {
                    //Get create instance
                    exchange_account_tbl NAccount = new exchange_account_tbl(
                            account_title, account_number, account_clear_code,
                            account_location, aacount_user_name, account_status,
                            DateTime.GetCurrentDateTime(), account_currency_type, DateTime.GetCurrentDateTime(),
                            account_balace, UserData
                    );

                    //get add new done
                    ExchangeAccount.AddNewExchangeAccount(NAccount);

                    return true;
                }
                else
                {
                    return false;
                }
            }
        }
        catch (Exception e)
        {

        }

        return false;
    }


    public boolean GetUpdateAccount(HttpServletRequest request,long id,String account_title, String account_number,String account_clear_code, String account_location,String aacount_user_name, String account_status,String account_currency_type, String account_balace)
    {
        try {

            users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);

            if(UserData!=null)
            {
                if(!UserData.getStatus().equals("InactiveFromAdmin"))
                {
                    //Get create instance
                    exchange_account_tbl NAccount = ExchangeAccount.GetExchangeAccountById(id);
                    NAccount.setAccount_title(account_title);
                    NAccount.setAccount_number(account_number);
                    NAccount.setAccount_clear_code(account_clear_code);
                    NAccount.setAccount_location(account_location);
                    NAccount.setAccount_user_name(aacount_user_name);
                    NAccount.setAccount_status(account_status);
                    NAccount.setAccount_status(account_status);
                    NAccount.setAccount_currency_type(account_currency_type);
                    NAccount.setAccount_balance(account_balace);
                    NAccount.setAccount_last_edit_datetime(DateTime.GetCurrentDateTime());

                    //get add new done
                    ExchangeAccount.GetUpdateExchangeAccount(NAccount);

                    return true;
                }
            }
        }
        catch (Exception e)
        {

        }

        return false;
    }



    public boolean GetChangeStatus(long id,String Status)
    {
        try {
            //Get create instance
            exchange_account_tbl NAccount = ExchangeAccount.GetExchangeAccountById(id);
            NAccount.setAccount_status(Status);
            NAccount.setAccount_last_edit_datetime(DateTime.GetCurrentDateTime());

            //get add new done
            ExchangeAccount.GetUpdateExchangeAccount(NAccount);

            return true;

        }
        catch (Exception e)
        {

        }

        return false;
    }



    public boolean GetChangeAccountStatus(HttpServletRequest request,String BankAccountId)
    {
        try {

            users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);
            if(UserData!=null)
            {
                //Get BankAccount Data
                exchange_account_tbl BankAccount = ExchangeAccount.GetExchangeAccountById(Long.parseLong(BankAccountId));
                //Check user
                if(BankAccount.getUser_id().getId()==UserData.getId())
                {
                    if(BankAccount.getAccount_status().equals("Active"))
                    {
                        BankAccount.setAccount_status("Inactive");
                        ExchangeAccount.GetUpdateExchangeAccount(BankAccount);
                        return true;
                    }
                    else if(BankAccount.getAccount_status().equals("Inactive"))
                    {
                        BankAccount.setAccount_status("Active");
                        ExchangeAccount.GetUpdateExchangeAccount(BankAccount);
                        return true;
                    }
                    else
                    {
                        return false;
                    }
                }
                else
                {
                    return false;
                }
            }
        }
        catch (Exception e)
        {

        }

        return false;
    }



    public exchange_account_tbl GetAccountData(HttpServletRequest request,String AccountId)
    {
        users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);
        if(UserData!=null)
        {
            exchange_account_tbl AccountData = ExchangeAccount.GetExchangeAccountById(Long.parseLong(AccountId));
            if(AccountData.getUser_id().getId()==UserData.getId())
            {
                return AccountData;
            }
        }
        return null;
    }



    public List<ExchnageBankAccountDTO> GetMyAccountData(HttpServletRequest request)
    {
        users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);
        if(UserData!=null)
        {
            List<exchange_account_tbl> AccountsData = ExchangeAccount.GetUserAccounts(UserData.getId());
            List<ExchnageBankAccountDTO> accountDTOs = new ArrayList<>();

            for (exchange_account_tbl account : AccountsData) {
                ExchnageBankAccountDTO dto = new ExchnageBankAccountDTO(
                        account.getId(),account.getAccount_title(),account.getAccount_number(),account.getAccount_clear_code(),account.getAccount_location(),
                        account.getAccount_user_name(),account.getAccount_status(),account.getAccount_submit_datetime(),account.getAccount_currency_type(),
                        account.getAccount_last_edit_datetime(),account.getAccount_balance()
                );

                accountDTOs.add(dto);
            }

            return accountDTOs;
        }
        return null;
    }



    public exchange_account_tbl GetAccountDataFromAdmin(String AccountId)
    {
        exchange_account_tbl AccountData = ExchangeAccount.GetExchangeAccountById(Long.parseLong(AccountId));
        return AccountData;
    }



    public List<exchange_account_tbl> GetUserBankAccounts(HttpServletRequest request)
    {
        return ExchangeAccount.GetUserAccounts(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId());
    }



    public List<exchange_account_tbl> GetSearchAccountFromAdmin(String Search)
    {
        return ExchangeAccount.GetSearchAccountFromAdmin(Search);
    }


}

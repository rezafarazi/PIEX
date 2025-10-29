package com.sorapp.jowncms.jowncms.Service.ExchangeAccount;

import com.sorapp.jowncms.jowncms.Concepts.IExchangeTransaction;
import com.sorapp.jowncms.jowncms.DTO.ExchnageBankAccountDTO;
import com.sorapp.jowncms.jowncms.Middleware.AdminAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthApiCheckMiddleware;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.*;
import com.sorapp.jowncms.jowncms.Concepts.IExchangeAccount;
import com.sorapp.jowncms.jowncms.Repository.ExchangeAccount_Repo;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;
import com.sorapp.jowncms.jowncms.Service.ExchangeCurrencyHistory.ExchangeCurrencyHistory_Service;
import com.sorapp.jowncms.jowncms.Service.ExchangeOrders.ExchangeOrders_Service;
import com.sorapp.jowncms.jowncms.Service.ExchangeTransaction.ExchangeTransaction_Service;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import com.sorapp.jowncms.jowncms.Service.Setting.Setting_Service;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import java.security.AllPermission;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ExchangeAccount_Service
{

    @Autowired
    ExchangeAccount_Repo ExchangeAccount;

    @Autowired
    ExchangeOrders_Repo ExchangeOrdersRepo;

    @Autowired
    ExchangeOrders_Service ExchangeOrderService;

    @Autowired
    ExchangeTransaction_Service ExchnageTransaction;

    @Autowired
    KYC_Service KYC;


    public exchange_account_tbl AddNewExchangeAccount(HttpServletRequest request,String account_title, String account_number,String account_clear_code, String account_location,String aacount_user_name, String account_status,String account_currency_type, String account_balace)
    {
        try {

            if(account_balace.equals(""))
            {
                account_balace="0";
            }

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
                            Float.parseFloat(account_balace), UserData
                    );

                    return ExchangeAccount.AddNewExchangeAccount(NAccount);
                }
                else
                {
                    return null;
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("New Bank Account Error : "+e.getMessage());
        }

        return null;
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
                    NAccount.setE_transfer(account_number);
                    NAccount.setShaba(account_clear_code);
                    NAccount.setAccount_location(account_location);
                    NAccount.setAccount_user_name(aacount_user_name);
//                    NAccount.setAccount_status(account_status);
                    NAccount.setAccount_status("WaitForAdminCheck");
                    NAccount.setAccount_currency_type(account_currency_type);
                    NAccount.setAccount_balance(NAccount.getAccount_balance() + Float.parseFloat(account_balace));
                    NAccount.setAccount_last_edit_datetime(DateTime.GetCurrentDateTime());

                    //get add new done
                    ExchangeAccount.GetUpdateExchangeAccount(NAccount);

                    return true;
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Error : "+e.getMessage());
        }

        return false;
    }




    public boolean GetUpdateAccountDitales(HttpServletRequest request,long id,String account_title,String account_e_transfer, String account_shaba, String account_username)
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
                    NAccount.setE_transfer(account_e_transfer);
                    NAccount.setShaba(account_shaba);
                    NAccount.setAccount_user_name(account_username);

                    NAccount.setAccount_last_edit_datetime(DateTime.GetCurrentDateTime());

                    //get add new done
                    ExchangeAccount.GetUpdateExchangeAccount(NAccount);

                    return true;
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Error : "+e.getMessage());
        }

        return false;
    }



    public boolean GetUpdateAccountBalance(HttpServletRequest request,long id, String account_balace)
    {
        try {

            users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);

            if(UserData!=null)
            {
                if(!UserData.getStatus().equals("InactiveFromAdmin"))
                {
                    //Get create instance
                    exchange_account_tbl NAccount = ExchangeAccount.GetExchangeAccountById(id);
                    if(NAccount.getUser_id().getId() == UserData.getId())
                    {
                        NAccount.setAccount_balance(NAccount.getAccount_balance() + Float.parseFloat(account_balace));
                        NAccount.setAccount_last_edit_datetime(DateTime.GetCurrentDateTime());

                        //get add new done
                        ExchangeAccount.GetUpdateExchangeAccount(NAccount);

                        return true;
                    }
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Error : "+e.getMessage());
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

            if(Status.equals("Reject"))
            {
                NAccount.setAccount_balance(0);
            }


            //Get Check receipts
            JSONArray AllReceipts = NAccount.getReceipt_code2();
//            System.out.println(AllReceipts.length());

            // Create a new JSONArray to hold the updated receipts
            JSONArray updatedReceipts = new JSONArray();

            for (var Receiptt : AllReceipts) {
                JSONObject Receipt = (JSONObject) Receiptt;
//                System.out.println("Updating receipt: " + Receipt.get("code"));

                // Update the status and datetime
                Receipt.put("status", "Done");
                Receipt.put("datetime", DateTime.GetCurrentDateTime());

                // Add the updated receipt to the new array
                updatedReceipts.put(Receipt);
            }

            NAccount.setReceipt_code(updatedReceipts.toString());



            if(Status.equals("Check"))
            {
                exchange_orders_tbl Order = ExchangeOrdersRepo.GetOrderByBankAccountId(id);

                List<exchange_transactions_tbl> Transactions = ExchnageTransaction.GetTransactionsByOrderId(Order.getId());

                for (int i = 0; i < Transactions.size(); i++) {
                    exchange_transactions_tbl UTransaction=Transactions.get(i);
                    UTransaction.setStatus("1");
                    ExchnageTransaction.GetSubmitTransaction(UTransaction);
                }
            }


            //get add new done
            ExchangeAccount.GetUpdateExchangeAccount(NAccount);

            return true;

        }
        catch (Exception e)
        {
            System.out.println("Error When Check BankPayment : "+e.getMessage());
        }

        return false;
    }




    public boolean GetChangeStatus(long bankId, String receipt, String status) {
        try {
            // Validate input parameters
            if (receipt == null || receipt.isEmpty() || status == null || status.isEmpty()) {
                return false;
            }

            // Fetch transactions
            List<exchange_transactions_tbl> transactions = ExchnageTransaction.GetTransactionsFromReceiptCode(receipt);


            // Get and update exchange account
            exchange_account_tbl account = ExchangeAccount.GetExchangeAccountById(bankId);
            account.setAccount_last_edit_datetime(DateTime.GetCurrentDateTime());

            if (transactions.isEmpty()) {
                return false;
            }

            // Update transaction statuses
            String transactionStatus = status.equals("Check") ? "1" : status.equals("Reject") ? "2" : null;

            if (transactionStatus == null) {
                return false;
            }

            String TransactionValue="0.0";

            for (exchange_transactions_tbl transaction : transactions) {
                transaction.setStatus(transactionStatus);
                ExchnageTransaction.GetSubmitTransaction(transaction);

                if(!transaction.getDiscription().equals("Commission")) {
                    if (account.getAccount_currency_type().equals("CAD")) {
                        if (Float.parseFloat(TransactionValue) < Float.parseFloat(transaction.getEq_cad()))
                            TransactionValue = transaction.getEq_cad();
                    } else if (account.getAccount_currency_type().equals("IRR")) {
                        if (Float.parseFloat(TransactionValue) < Float.parseFloat(transaction.getEq_irr()))
                            TransactionValue = transaction.getEq_irr();
                    }
                }
            }

            // Update receipt status
            updateReceiptStatus(account, receipt, status);

            // Handle rejection-specific logic
            if ("Reject".equals(status))
            {
//                float sumAllTransactions = 0;
//                for (exchange_transactions_tbl transaction : transactions) {
//                    if (!"Commission".equals(transaction.getDiscription())) {
//                        if(account.getAccount_currency_type().equals("CAD")) {
//                            sumAllTransactions += Float.parseFloat(transaction.getEq_cad());
//                        }
//                        else if(account.getAccount_currency_type().equals("IRR")){
//                            sumAllTransactions += Float.parseFloat(transaction.getEq_irr());
//                        }
//                    }
//                }

                float sumAllTransactions = Float.parseFloat(TransactionValue.toString());
                account.setAccount_balance(account.getAccount_balance() - sumAllTransactions);

            }

            // Update account status
//            if (ExchnageTransaction.GetCheckTransactionsCheckVerifedOrNot()) {
//                account.setAccount_status("Active");
//            } else {
//                account.setAccount_status("Pending");
//            }

            // Save changes
            if(!account.getReceipt_code().toUpperCase().contains("WAIT")) {
                account.setAccount_status("Active");
            }

            ExchangeAccount.GetUpdateExchangeAccount(account);

            return true;

        } catch (Exception e) {
            System.out.println("Error When Check BankPayment: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    private void updateReceiptStatus(exchange_account_tbl account, String receipt, String status) {
        JSONArray allReceipts = account.getReceipt_code2();
        JSONArray updatedReceipts = new JSONArray();
        String receiptStatus = "Check".equals(status) ? "Done" : "Rejected";

        for (Object receiptObj : allReceipts) {
            JSONObject receiptJson = (JSONObject) receiptObj;

            if (receipt.equals(receiptJson.get("code"))) {
                receiptJson.put("status", receiptStatus);
                receiptJson.put("datetime", DateTime.GetCurrentDateTime());
            }

            updatedReceipts.put(receiptJson);
        }

        account.setReceipt_code(updatedReceipts.toString());
    }



    public boolean GetChangeBalance(HttpServletRequest request,long id,float Nbalance)
    {
        try {

            //Get create instance
            exchange_account_tbl NAccount = ExchangeAccount.GetExchangeAccountById(id);
            float Old_Balance=NAccount.getAccount_balance();

            NAccount.setAccount_balance(Nbalance);
            NAccount.setAccount_last_edit_datetime(DateTime.GetCurrentDateTime());

            //get add new done
            ExchangeAccount.GetUpdateExchangeAccount(NAccount);

            //Get calculate new balance
            float NewBalance=Old_Balance - Nbalance;


            float CAD = (new JSONObject(ExchangeCurrencyHistory_Service.CurrencyList.getCurrency()).getFloat("IRR"));
            float ExchangeRate = Setting_Service.convertCurrency(1,NAccount.getAccount_currency_type(),(NAccount.getAccount_currency_type().equals("CAD")?"IRR":"CAD"),CAD);


            //Get submit transactions
//            exchange_transactions_tbl NTransaction=new exchange_transactions_tbl(
//                    DateTime.GetCurrentDateTime(),DateTime.GetCurrentDateTime(),
//                    NAccount.getAccount_currency_type(), ExchangeRate,
//                    NewBalance,"1",
//                    "OFFLINE",NAccount.getUser_id(),
//                    AdminAuthCheckMiddleware.user_data
//            );
//
//
//            //Get submit transaction
//            ExchangeTransactionService.AddNewTransaction(NTransaction);


            return true;

        }
        catch (Exception e)
        {
            System.out.println("Errro New Balance : "+e.getMessage());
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
                        account.getId(),account.getAccount_title(),account.getE_transfer(),account.getShaba(),account.getAccount_location(),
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


    public List<exchange_account_tbl> GetWaitForCheckAccountsFromAdmin()
    {
        return ExchangeAccount.GetWaitForCheckAccountFromAdmin();
    }


    public String GetTopBalance(HttpServletRequest request)
    {
        //Get user data
        users_tbl UserData=UserAuthCheckMiddleware.getAuthenticatedUser(request);

        //Get result
        return ExchangeAccount.GetTopBalance(UserData.getId()).toString();
    }


    public Float GetTotalBalanceByUser(HttpServletRequest request)
    {
        users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);
        if(UserData != null) {
            return ExchangeAccount.GetTotalBalanceByUser(UserData.getId());
        }
        return 0.0f;
    }

    public Float GetTotalBalanceByUserAndCurrency(HttpServletRequest request, String currency_type)
    {
        users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);
        if(UserData != null) {
            return ExchangeAccount.GetTotalBalanceByUserAndCurrency(UserData.getId(), currency_type);
        }
        return 0.0f;
    }

    public Float GetTotalBalanceByUserId(int user_id)
    {
        return ExchangeAccount.GetTotalBalanceByUser(user_id);
    }

    public Float GetTotalBalanceByUserIdAndCurrency(int user_id, String currency_type)
    {
        return ExchangeAccount.GetTotalBalanceByUserAndCurrency(user_id, currency_type);
    }

    public Float GetAllAccountsBalance()
    {
        return ExchangeAccount.GetTotalBalance();
    }

    public Float GetTotalBalanceByCurrency(String currency_type)
    {
        return ExchangeAccount.GetTotalBalanceByCurrency(currency_type);
    }

    public List<exchange_account_tbl> GetAccountsWithBalanceGreaterThan(Float min_balance)
    {
        return ExchangeAccount.GetAccountsWithBalanceGreaterThan(min_balance);
    }

    public Long GetAccountCountByUser(HttpServletRequest request)
    {
        users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);
        if(UserData != null) {
            return ExchangeAccount.GetAccountCountByUser(UserData.getId());
        }
        return 0L;
    }

    public Float GetAverageBalanceByUser(HttpServletRequest request)
    {
        users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);
        if(UserData != null) {
            Float totalBalance = ExchangeAccount.GetTotalBalanceByUser(UserData.getId());
            Long accountCount = ExchangeAccount.GetAccountCountByUser(UserData.getId());

            if(accountCount > 0) {
                return totalBalance / accountCount;
            }
        }
        return 0.0f;
    }


    public Float calculateCreditInUse(int userId) {
        try {
            // Fetch active or pending transactions for the user
            List<exchange_account_tbl> transactions = ExchangeAccount.GetUserAccounts(userId);
            Float creditInUse = 0.0f;
            for (exchange_account_tbl transaction : transactions) {
                if (transaction.getAccount_currency_type().equals("CAD")) { // Filter for CAD
                    creditInUse += transaction.getAccount_balance(); // Assuming getAmount() returns the transaction amount
                }
            }
            return creditInUse;
        } catch (Exception e) {
            return 0.0f; // Handle errors gracefully
        }
    }

    public Map<String, String> calculateBalanceChange(HttpServletRequest request, String currencyType) {
        try {
            users_tbl user = UserAuthCheckMiddleware.getAuthenticatedUser(request);
            int userId = user.getId();

            Float currentBalance = ExchangeAccount.GetTotalBalanceByUserAndCurrency(userId, currencyType);
            Float lastMonthBalance = ExchangeAccount.GetTotalBalanceByUserAndCurrencyForDate(userId, currencyType, DateTime.getLastMonthDate());

            Float changePercent = 0.0f;
            Float sinceLastMonthPercent = 0.0f;
            if (lastMonthBalance != null && lastMonthBalance != 0) {
                changePercent = ((currentBalance - lastMonthBalance) / lastMonthBalance) * 100;
                sinceLastMonthPercent = changePercent; // Adjust logic as needed
            }

            Map<String, String> result = new HashMap<>();
            result.put("changePercent", String.format("%.2f", changePercent));
            result.put("sinceLastMonthPercent", String.format("%.2f", sinceLastMonthPercent));
            return result;
        } catch (Exception e) {
            Map<String, String> result = new HashMap<>();
            result.put("changePercent", "0.00");
            result.put("sinceLastMonthPercent", "0.00");
            return result;
        }
    }


    public float GetUserSumCadBalance(HttpServletRequest request)
    {
        users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);
        return ExchangeAccount.GetUserSumBankBalanceByCurrency(UserData.getId(),"CAD");
    }

    public float GetUserSumIrrBalance(HttpServletRequest request)
    {
        users_tbl UserData = UserAuthCheckMiddleware.getAuthenticatedUser(request);
        return ExchangeAccount.GetUserSumBankBalanceByCurrency(UserData.getId(),"IRR");
    }
}

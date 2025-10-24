package com.sorapp.jowncms.jowncms.Service.ExchangeOrders;

import com.sorapp.jowncms.jowncms.Concepts.IFileUpload;
import com.sorapp.jowncms.jowncms.Middleware.AdminAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthApiCheckMiddleware;
import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.*;
import com.sorapp.jowncms.jowncms.Repository.ExchangeAccount_Repo;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;
import com.sorapp.jowncms.jowncms.Service.ExchangeCurrencyHistory.ExchangeCurrencyHistory_Service;
import com.sorapp.jowncms.jowncms.Service.ExchangeTransaction.ExchangeTransaction_Service;
import com.sorapp.jowncms.jowncms.Service.File.File_Service;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import com.sorapp.jowncms.jowncms.Service.Setting.Setting_Service;
import org.apache.catalina.User;
import org.aspectj.weaver.ast.Or;
import org.jboss.jandex.Main;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Nullable;
import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.List;

@Component
public class ExchangeOrders_Service
{

    @Autowired
    IFileUpload FileUploadRepo;

    @Autowired
    ExchangeOrders_Repo ExchangeOrderRepo;

    @Autowired
    ExchangeAccount_Repo ExchangeAccountRepo;

    @Autowired
    ExchangeCurrencyHistory_Service History;

    @Autowired
    KYC_Service KYC;

    @Autowired
    ExchangeTransaction_Service TransactionService;

    @Autowired
    Setting_Service Setting;
    public static float Commission_CAD=0;
    public static float Commission_IRR=0;


    public boolean AddNewOrder(HttpServletRequest request,String opration, String currency_value, String currency_type, String currency_account_name, MultipartFile receiptimage,String receiptnumber,String mostpay_cad,String mostpay_irr)
    {
        try
        {
            //Get Setting Commission Values
            FillComissions();

            //Get User Data
            users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);

            //Get KYC
            kyc_tbl KYCDATA = KYC.GetKYCByUserId(UserData.getId());

            if(!KYCDATA.getStatus().equals("1"))
            {
                return false;
            }

            //Get account
            exchange_account_tbl account = ExchangeAccountRepo.GetExchangeAccountById(Long.parseLong(currency_account_name));
            JSONArray JReceipts;
            JSONObject JReceipt;
            try
            {
                JReceipts = new JSONArray(account.getReceipt_code());
                JReceipt=new JSONObject();
                JReceipt.put("code",receiptnumber);
                JReceipt.put("currency",currency_type);
                JReceipt.put("status","WaitForAdminCheck");

                if(opration.toUpperCase().equals("SELL"))
                    JReceipt.put("value",mostpay_cad);
                else
                    JReceipt.put("value",mostpay_irr);
            }
            catch (Exception e)
            {
                JReceipts = new JSONArray();
                JReceipt=new JSONObject();
                JReceipt.put("code",receiptnumber);
                JReceipt.put("currency",currency_type);
                JReceipt.put("status","Wait");

                if(opration.toUpperCase().equals("SELL"))
                    JReceipt.put("value",mostpay_cad);
                else
                    JReceipt.put("value",mostpay_irr);
            }
            JReceipts.put(JReceipt);

            account.setReceipt_code(JReceipts.toString());
            account.setAccount_status("WaitForAdminCheck");
            ExchangeAccountRepo.GetUpdateExchangeAccount(account);


            //Get value when sell
            String ValueWhenSell="";
            float commission_value;
            float currency_value_before_commission;
            if(!currency_type.equals("IRR"))
            {
                JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
                float ValueCurrencyWhenSell=Float.parseFloat(ValueWhenSellData.get("IRR").toString());
                float ValueUserHave=Float.parseFloat(currency_value);
                ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave)+"";

                currency_value_before_commission = Float.parseFloat(currency_value);
                currency_value = (calculateFinalAssetValue(Float.parseFloat(currency_value),Commission_CAD,true))+"";
                commission_value = Float.parseFloat(currency_value) - currency_value_before_commission ;
                currency_value=currency_value_before_commission+"";
            }
            else
            {
                JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
                float ValueCurrencyWhenSell=Float.parseFloat(ValueWhenSellData.get(currency_type).toString());
                float ValueUserHave=Float.parseFloat(currency_value);
                ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave)+"";

                currency_value_before_commission = Float.parseFloat(currency_value);
                currency_value = (calculateFinalAssetValue(Float.parseFloat(currency_value),Commission_IRR,true))+"";
                commission_value = Float.parseFloat(currency_value) - currency_value_before_commission;
                currency_value=currency_value_before_commission+"";
            }


            exchange_orders_tbl NOrder = new exchange_orders_tbl(opration, currency_type, Float.parseFloat(currency_value),
                    "Pending", DateTime.GetCurrentDateTime(), DateTime.GetCurrentDateTime(), null,null,ValueWhenSell,false,commission_value,
                    null,mostpay_cad,mostpay_irr);

            if(opration.equals("Sell"))
            {
                NOrder.setSeller_user_id(UserData);
                NOrder.setSeller_account_id(account);

                if(receiptimage == null)
                {
                    NOrder.setSeller_receipt_number(receiptnumber);
                }
                else
                {
                    NOrder.setSeller_receipt_id(FileUploadRepo.UploadFile_Repo(receiptimage));
                }
            }
            else if(opration.equals("Buy"))
            {
                NOrder.setUser_id(UserData);
                NOrder.setAccount_id(account);

                if(receiptimage == null)
                {
                    NOrder.setUser_receipt_number(receiptnumber);
                }
                else
                {
                    NOrder.setUser_receipt_id(FileUploadRepo.UploadFile_Repo(receiptimage));
                }
            }

//            exchange_orders_backups_tbl BackupOrder = new exchange_orders_backups_tbl("Sell", currency_type, Float.parseFloat(currency_value),
//                    "Pending", DateTime.GetCurrentDateTime(), DateTime.GetCurrentDateTime(), UserData,account,ValueWhenSell,false,commission_value,
//                    FileUploadRepo.UploadFile_Repo(receiptimage),mostpay_cad,mostpay_irr);


            //Get Add new Order
            ExchangeOrderRepo.AddNewOrder(NOrder);



            //Get add Transactions
            /*********************************Main Transaction****************************************/
            exchange_transactions_tbl MainTransaction=new exchange_transactions_tbl();
            MainTransaction.setDatetime(DateTime.GetCurrentDateTime());
            MainTransaction.setSubmit_datetime(DateTime.GetCurrentDateTime());
            MainTransaction.setTotal_value(NOrder.getTotal_value());
            MainTransaction.setExchange_rate(0);
            MainTransaction.setStatus("0");
            MainTransaction.setUser_id(UserData);
            MainTransaction.setOrder_id(NOrder);
            MainTransaction.setDiscription(receiptnumber);
            MainTransaction.setReceipt_code(receiptnumber);
            MainTransaction.setEq_cad(NOrder.getMostpay_cad());
            MainTransaction.setEq_irr(NOrder.getMostpay_irr());

            if(opration.equals("Sell"))
            {
                MainTransaction.setCurrency("CAD");
                MainTransaction.setPayment_method("E-Transfer");
            }
            else if(opration.equals("Buy"))
            {
                MainTransaction.setCurrency("IRR");
                MainTransaction.setPayment_method("Shaba");
            }

            TransactionService.AddNewTransaction(MainTransaction);
            /*********************************Main Transaction****************************************/

            /*********************************Commisson Transaction****************************************/
            exchange_transactions_tbl CommissionTransaction=new exchange_transactions_tbl();
            CommissionTransaction.setDatetime(DateTime.GetCurrentDateTime());
            CommissionTransaction.setSubmit_datetime(DateTime.GetCurrentDateTime());
            CommissionTransaction.setTotal_value(commission_value);
            CommissionTransaction.setExchange_rate(0);
            CommissionTransaction.setStatus("0");
            CommissionTransaction.setUser_id(UserData);
            CommissionTransaction.setOrder_id(NOrder);
            CommissionTransaction.setDiscription("Commission");
            CommissionTransaction.setReceipt_code(receiptnumber);
            MainTransaction.setEq_cad("0");
            MainTransaction.setEq_irr("0");

            if(opration.equals("Sell"))
            {
                CommissionTransaction.setCurrency("CAD");
                CommissionTransaction.setPayment_method("E-Transfer");
            }
            else if(opration.equals("Buy"))
            {
                CommissionTransaction.setCurrency("IRR");
                CommissionTransaction.setPayment_method("Shaba");
            }

            TransactionService.AddNewTransaction(CommissionTransaction);
            /*********************************Main Transaction****************************************/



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


    public boolean GetCancelOrderFromAdmin(HttpServletRequest request,String OrderId)
    {
        try
        {
            //Get User Data
            users_tbl UserData = AdminAuthCheckMiddleware.user_data;

            //Get order
            exchange_orders_tbl Order = ExchangeOrderRepo.GetOrder(Long.parseLong(OrderId));

            if(UserData.getUser_type().equals("ADMIN"))
            {
                Order.setPayment_status("CancelFromAdmin");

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


    public boolean GetCancelOrderOverFromAdmin(HttpServletRequest request,String OrderId)
    {
        try
        {
            //Get User Data
            users_tbl UserData = AdminAuthCheckMiddleware.user_data;

            //Get order
            exchange_orders_tbl Order = ExchangeOrderRepo.GetOrder(Long.parseLong(OrderId));

//            if((!Order.getSeller_account_id().getAccount_status().equals("Check") && !Order.getAccount_id().getAccount_status().equals("Check")) || (!Order.getSeller_account_id().getAccount_status().equals("Active") && !Order.getAccount_id().getAccount_status().equals("Active")))
//            {
//                return false;
//            }

            if(UserData.getUser_type().equals("ADMIN"))
            {
                //Get update user Bank account
//                if(Order.getUser_id() != null)
//                {
//                    //Get Update seller Bank account
//                    exchange_account_tbl user_bank_account=Order.getAccount_id();
//                    //float NSellerBalance = seller_bank_account.getAccount_balance() + Order.getTotal_value();
//                    //seller_bank_account.setAccount_balance(NSellerBalance);
//                    //ExchangeAccountRepo.GetUpdateExchangeAccount(seller_bank_account);
//
//                    //exchange_account_tbl user_bank_account = Order.getAccount_id();
//                    //float NBalance = Order.getAccount_id().getAccount_balance() - Order.getTotal_value();
//                    //user_bank_account.setAccount_balance(NBalance);
//
//                    user_bank_account.setAccount_balance(user_bank_account.getAccount_balance() - Float.parseFloat(Order.getMostpay_cad()));
//                    ExchangeAccountRepo.GetUpdateExchangeAccount(user_bank_account);
//                }
//                else if(Order.getSeller_user_id() != null)
//                {
//                    //Get Update seller Bank account
//                    exchange_account_tbl seller_bank_account=Order.getSeller_account_id();
////                    float NSellerBalance = seller_bank_account.getAccount_balance() + Order.getTotal_value();
////                    seller_bank_account.setAccount_balance(NSellerBalance);
////                    ExchangeAccountRepo.GetUpdateExchangeAccount(seller_bank_account);
////
////                    exchange_account_tbl user_bank_account = Order.getSeller_account_id();
////                    float NBalance = seller_bank_account.getAccount_balance() - Order.getTotal_value();
////                    user_bank_account.setAccount_balance(NBalance);
//                    seller_bank_account.setAccount_balance(seller_bank_account.getAccount_balance() - Float.parseFloat(Order.getMostpay_cad()));
//                    ExchangeAccountRepo.GetUpdateExchangeAccount(seller_bank_account);
//                }


                float SellerBalance = Order.getSeller_account_id().getAccount_balance();
                exchange_account_tbl SellerBalanceAccount = Order.getSeller_account_id();
                if(SellerBalanceAccount.getAccount_currency_type().equals("CAD")) {
                    SellerBalanceAccount.setAccount_balance(SellerBalance - Float.parseFloat(Order.getMostpay_cad()));
                }
                else{
                    SellerBalanceAccount.setAccount_balance(SellerBalance - Float.parseFloat(Order.getMostpay_irr()));
                }
                ExchangeAccountRepo.GetUpdateExchangeAccount(SellerBalanceAccount);


                float BuyerBalance = Order.getAccount_id().getAccount_balance();
                exchange_account_tbl BuyerBalanceAccount = Order.getAccount_id();
                if(BuyerBalanceAccount.getAccount_currency_type().equals("CAD")) {
                    BuyerBalanceAccount.setAccount_balance(BuyerBalance - Float.parseFloat(Order.getMostpay_cad()));
                }
                else{
                    BuyerBalanceAccount.setAccount_balance(BuyerBalance - Float.parseFloat(Order.getMostpay_irr()));
                }
                ExchangeAccountRepo.GetUpdateExchangeAccount(BuyerBalanceAccount);


                Order.setPayment_status("1");
                Order.setTransaction_status(true);
                Order.setSeller_receipt_status(true);
                Order.setUser_receipt_status(true);
                Order.setPayment_status("Over");

                //Get submit
                ExchangeOrderRepo.UpdateOrder(Order);

                //********************************* Get Transfer money********************************/
//                exchange_account_tbl SellerBank = Order.getSeller_account_id();
//                exchange_account_tbl BuyerBank = Order.getAccount_id();
//
//                SellerBank.setAccount_location("IR");
//                SellerBank.setAccount_currency_type("IRR");
//
//                BuyerBank.setAccount_location("CA");
//                BuyerBank.setAccount_currency_type("CAD");
//
////                SellerBank.setAccount_balance(Float.parseFloat(Order.getMostpay_irr()));
////                BuyerBank.setAccount_balance(Float.parseFloat(Order.getMostpay_cad()));
//                SellerBank.setAccount_balance(SellerBank.getAccount_balance() - Float.parseFloat(Order.getMostpay_cad()));
//                BuyerBank.setAccount_balance(BuyerBank.getAccount_balance() - Float.parseFloat(Order.getMostpay_irr()));
//
//                ExchangeAccountRepo.GetUpdateExchangeAccount(SellerBank);
//                ExchangeAccountRepo.GetUpdateExchangeAccount(BuyerBank);
                //********************************* Get Transfer money********************************/

                return true;
            }
        }
        catch (Exception e)
        {
            System.out.println("Error When Cancel Order : "+e.getMessage());
        }
        return false;
    }


    public boolean GetTackOrder(HttpServletRequest request,long OrderId,long BankAccountId,String Value)
    {
        //Get Order
        exchange_orders_tbl Order=ExchangeOrderRepo.GetOrder(OrderId);

        //Get User
        users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);

        //Get KYC
        kyc_tbl KYCData = KYC.GetKYCByUserId(UserData.getId());

//        System.out.println("1");

        //Get check user
        if(!UserData.getStatus().equals("1") && !KYCData.getStatus().equals("1"))
        {
//            System.out.println("2");
            return false;
        }

        //Get Check value
//        System.out.println("Have value : "+Float.parseFloat(Order.getTotal_value()+""));
//        System.out.println("Send value : "+Float.parseFloat(Value));
        if(Float.parseFloat(Order.getTotal_value()+"") < Float.parseFloat(Value))
        {
//            System.out.println("3");
            return false;
        }

//        System.out.println("4");
        /******************************************************************/
        //Get calculate new value
        float NewTotalValue = Order.getTotal_value() - Float.parseFloat(Value);

//        System.out.println("5");
        //Get Update Current Order
        Order.setTotal_value(Float.parseFloat(Value));

//        System.out.println("6");
        //Get value when sell
        String ValueWhenSell="";
        if(!Order.getCurrency_type().equals("IRR"))
        {
            JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
            float ValueCurrencyWhenSell=Float.parseFloat(ValueWhenSellData.get("IRR").toString());
            float ValueUserHave=Float.parseFloat(Value);
            ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave)+"";
        }
        else
        {
            JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
            float ValueCurrencyWhenSell=Float.parseFloat(ValueWhenSellData.get(Order.getCurrency_type()).toString());
            float ValueUserHave=Float.parseFloat(Value);
            ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave)+"";

        }
//        System.out.println("7");
        Order.setValue_when_sell(ValueWhenSell);

        if(Order.getOpration().equals("Buy")) {
            Order.setSeller_user_id(UserData);
            Order.setSeller_account_id(ExchangeAccountRepo.GetExchangeAccountById(BankAccountId));
        }
        else{
            Order.setUser_id(UserData);
            Order.setAccount_id(ExchangeAccountRepo.GetExchangeAccountById(BankAccountId));
        }


        Order.setPayment_status("Matched");
        Order.setEdit_datetime(DateTime.GetCurrentDateTime());
        ExchangeOrderRepo.UpdateOrder(Order);
//        System.out.println("8");
        /******************************************************************/


        //Get Update seller Bank account
        exchange_account_tbl seller_bank_account=Order.getSeller_account_id();
        float NSellerBalance = seller_bank_account.getAccount_balance() - Order.getTotal_value();
        seller_bank_account.setAccount_balance(NSellerBalance);
        ExchangeAccountRepo.GetUpdateExchangeAccount(seller_bank_account);

        //Get update user Bank account
        exchange_account_tbl user_bank_account=Order.getAccount_id();
        float NBalance = seller_bank_account.getAccount_balance() + Order.getTotal_value();
        user_bank_account.setAccount_balance(NBalance);
        ExchangeAccountRepo.GetUpdateExchangeAccount(user_bank_account);


        /******************************************************************/
        if(NewTotalValue != 0) {
            Order.setTotal_value(NewTotalValue);
//        System.out.println("9");
            //Get value when sell
            if (!Order.getCurrency_type().equals("IRR")) {
//            System.out.println("10");
                JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
                float ValueCurrencyWhenSell = Float.parseFloat(ValueWhenSellData.get("IRR").toString());
                float ValueUserHave = NewTotalValue;
                ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave) + "";
            } else {
//            System.out.println("11");
                JSONObject ValueWhenSellData = new JSONObject(History.GetLatestCurrencyData().getCurrency());
                float ValueCurrencyWhenSell = Float.parseFloat(ValueWhenSellData.get(Order.getCurrency_type()).toString());
                float ValueUserHave = NewTotalValue;
                ValueWhenSell = (ValueCurrencyWhenSell * ValueUserHave) + "";

            }
//        System.out.println("12");
            Order.setValue_when_sell(ValueWhenSell);
            Order.setUser_id(null);
            Order.setPayment_status("Pending");
            Order.setSubmit_datetime(DateTime.GetCurrentDateTime());
            Order.setEdit_datetime(DateTime.GetCurrentDateTime());
            Order.setComission(0);
            ExchangeOrderRepo.AddNewOrder(Order);
//        System.out.println("13");
        }
        /******************************************************************/

        return true;

    }



    public boolean GetTackOrderReceipt(HttpServletRequest request,long OrderId,long BankAccountId,String receipt_code) {

//        System.out.println("OID : "+OrderId);
        //Get Order
        exchange_orders_tbl Order = ExchangeOrderRepo.GetOrder(OrderId);

        //Get User
        users_tbl UserData = UserAuthApiCheckMiddleware.UserAuth(request);

        //Get KYC
        kyc_tbl KYCData = KYC.GetKYCByUserId(UserData.getId());

        //Get check user
        if (!UserData.getStatus().equals("1") && !KYCData.getStatus().equals("1")) {
            return false;
        }

        /******************************************************************/
        float NewTotalValue = Order.getTotal_value();

        if (Order.getOpration().equals("Sell")) {
            Order.setUser_id(UserData);
            Order.setUser_receipt_number(receipt_code);
            Order.setPayment_status("Matched");
            Order.setEdit_datetime(DateTime.GetCurrentDateTime());
            Order.setAccount_id(ExchangeAccountRepo.GetExchangeAccountById(BankAccountId));

            ExchangeOrderRepo.UpdateOrder(Order);
        } else {
            Order.setSeller_user_id(UserData);
            Order.setSeller_receipt_number(receipt_code);
            Order.setPayment_status("Matched");
            Order.setEdit_datetime(DateTime.GetCurrentDateTime());
            Order.setSeller_account_id(ExchangeAccountRepo.GetExchangeAccountById(BankAccountId));

            ExchangeOrderRepo.UpdateOrder(Order);
        }

        /******************************************************************/

        //Account
//        exchange_account_tbl Account = ExchangeAccountRepo.GetExchangeAccountById(BankAccountId);
//
//        if (Order.getOpration().equals("Sell")) {
//            Account.setAccount_balance(Float.parseFloat(Order.getMostpay_irr()));
//            Account.setAccount_location("IR");
//            Account.setAccount_currency_type("IRR");
//        }
//        else {
//            Account.setAccount_balance(Float.parseFloat(Order.getMostpay_cad()));
//            Account.setAccount_location("CA");
//            Account.setAccount_currency_type("CAD");
//        }
//
//        ExchangeAccountRepo.GetUpdateExchangeAccount(Account);



        //Get Update receipt code in Bank Account
        exchange_account_tbl ExchangeAccount = ExchangeAccountRepo.GetExchangeAccountById(BankAccountId);
        JSONArray JReceipts;
        JSONObject JReceipt;
        try
        {
            JReceipts = new JSONArray(ExchangeAccount.getReceipt_code());
            JReceipt=new JSONObject();
            JReceipt.put("code",receipt_code);
            JReceipt.put("currency",(Order.getOpration().equals("Sell"))?"IRR":"CAD");
            JReceipt.put("value",(Order.getOpration().equals("Sell"))?Order.getMostpay_irr():Order.getMostpay_cad());
            JReceipt.put("status","WaitForAdminCheck");
        }
        catch (Exception e)
        {
            JReceipts = new JSONArray();
            JReceipt=new JSONObject();
            JReceipt.put("code",receipt_code);
            JReceipt.put("currency",(Order.getOpration().equals("Sell"))?"IRR":"CAD");
            JReceipt.put("value",(Order.getOpration().equals("Sell"))?Order.getMostpay_irr():Order.getMostpay_cad());
            JReceipt.put("status","Wait");
        }
        JReceipts.put(JReceipt);

        ExchangeAccount.setReceipt_code(JReceipts.toString());
        ExchangeAccountRepo.GetUpdateExchangeAccount(ExchangeAccount);





        //Get Transaction
        exchange_transactions_tbl MainTransaction=new exchange_transactions_tbl();
        MainTransaction.setDatetime(DateTime.GetCurrentDateTime());
        MainTransaction.setSubmit_datetime(DateTime.GetCurrentDateTime());
        MainTransaction.setExchange_rate(0);
        MainTransaction.setStatus("0");
        MainTransaction.setUser_id(UserData);
        MainTransaction.setOrder_id(Order);
        MainTransaction.setReceipt_code(receipt_code);
        MainTransaction.setDiscription(receipt_code);

        if(Order.getOpration().equals("Sell"))
        {
            MainTransaction.setTotal_value(Float.parseFloat(Order.getMostpay_irr()));
            MainTransaction.setCurrency("IRR");
            MainTransaction.setPayment_method("Shaba");

            MainTransaction.setEq_irr(Order.getMostpay_irr());
            MainTransaction.setEq_cad(Order.getMostpay_cad());
        }
        else if(Order.getOpration().equals("Buy"))
        {
            MainTransaction.setTotal_value(Float.parseFloat(Order.getMostpay_cad()));
            MainTransaction.setCurrency("CAD");
            MainTransaction.setPayment_method("E-Transfer");

            MainTransaction.setEq_irr(Order.getMostpay_irr());
            MainTransaction.setEq_cad(Order.getMostpay_cad());
        }

        TransactionService.AddNewTransaction(MainTransaction);



        return true;

    }




    public List<exchange_orders_tbl> GetSearch(String order_id)
    {
        return ExchangeOrderRepo.GetSearch(order_id);
    }


    public boolean ChangeCommissionValue(HttpServletRequest request,long OrderId,float NCommision)
    {
        //Get Order
        exchange_orders_tbl Order=ExchangeOrderRepo.GetOrder(OrderId);

        //Get User
        users_tbl ChangerUserId = AdminAuthCheckMiddleware.user_data;

        //Get set last user changer
        Order.setLast_user_changer(ChangerUserId);

        //Get calculate ncommision
        float sell = Order.getTotal_value();
        float old_commision_value = Order.getComission();
        float NewTotal = (sell+old_commision_value)-NCommision;

        Order.setComission(NCommision);
        Order.setTotal_value(NewTotal);

        ExchangeOrderRepo.UpdateOrder(Order);

        return true;
    }


    private void FillComissions()
    {
        JSONObject jsonObject=new JSONObject(Setting.GetSetting().getParametrs());

        float commission_cad = 0;
        float commission_irr = 0;
        try
        {
            commission_cad = Float.parseFloat(jsonObject.get("commission_cad").toString());
            commission_irr = Float.parseFloat(jsonObject.get("commission_irr").toString());
        }
        catch (Exception e)
        {
            System.out.println("E : "+e.getMessage());
        }

        Commission_CAD=commission_cad;
        Commission_IRR=commission_irr;
    }



    public static float calculateFinalAssetValue(float assetValue, float commission,boolean rev)
    {
        float finalValue;

        if(rev)
        {
            if (commission > 100) {
                // If commission is greater than 100, subtract it as a fixed amount
                finalValue = assetValue + commission;
            } else {
                // If commission is 100 or less, treat it as a percentage and subtract
                finalValue = assetValue + (assetValue * commission / 100);
            }
        }
        else {
            if (commission > 100) {
                // If commission is greater than 100, subtract it as a fixed amount
                finalValue = assetValue - commission;
            } else {
                // If commission is 100 or less, treat it as a percentage and subtract
                finalValue = assetValue - (assetValue * commission / 100);
            }
        }

        return finalValue;
    }


}

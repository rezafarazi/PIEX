package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;

import java.util.List;

public interface IExchangeAccount
{
    public exchange_account_tbl AddNewExchangeAccount(exchange_account_tbl NExchangeAccount);

    public exchange_account_tbl GetExchangeAccountById(long id);

    public exchange_account_tbl GetExchangeAccountByNumber(String Number);

    public exchange_account_tbl GetExchangeAccountByClearNumber(String ClearNumber);

    public List<exchange_account_tbl> GetUserAccounts(int user_id);

    public List<exchange_account_tbl> GetSearchAccountFromAdmin(String Search);

    public List<exchange_account_tbl> GetWaitForCheckAccountFromAdmin();

    public exchange_account_tbl GetUpdateExchangeAccount(exchange_account_tbl NExchangeAccount);

    public Float GetTopBalance(int user_id);

    // New methods for balance summation
    public Float GetTotalBalanceByUser(int user_id);

    public Float GetTotalBalanceByUserAndCurrency(int user_id, String currency_type);

    public Float GetTotalBalance();

    public Float GetTotalBalanceByCurrency(String currency_type);

    public List<exchange_account_tbl> GetAccountsWithBalanceGreaterThan(Float min_balance);

    public Long GetAccountCountByUser(int user_id);

    public float GetTotalBalanceByUserAndCurrencyForDate(long userId, String currencyType, String Month);

    public float GetUserSumBankBalanceByCurrency(int user_id,String Currency);

    public boolean CheckVerifedBankBalance(int user_id,String Currency);

}
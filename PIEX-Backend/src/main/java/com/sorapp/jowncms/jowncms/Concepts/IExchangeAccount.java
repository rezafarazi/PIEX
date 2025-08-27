package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;

import java.util.List;

public interface IExchangeAccount
{

    public exchange_account_tbl AddNewExchangeAccount(exchange_account_tbl NExchangeAccount);

    public exchange_account_tbl GetExchangeAccountById(long id);

    public exchange_account_tbl GetExchangeAccountByNumber(String Number);

    public exchange_account_tbl GetExchangeAccountByClearNumber(String ClearNumber);

    public List<exchange_account_tbl> GetUserAccounts(int user_id);

    public List<exchange_account_tbl> GetSearchAccountFromAdmin(String Search);

    public exchange_account_tbl GetUpdateExchangeAccount(exchange_account_tbl NExchangeAccount);

}

package com.sorapp.jowncms.jowncms.Repository;

import com.sorapp.jowncms.jowncms.Models.exchange_transactions_tbl;

import java.util.List;

public interface ExchangeTransaction_Repo
{

    public void AddNewTransaction(exchange_transactions_tbl transaction);

    public exchange_transactions_tbl GetTransaction(int transaction_id);

    public void GetSubmitTransaction(exchange_transactions_tbl transaction);

    public List<exchange_transactions_tbl> GetTransactionsFromUserSide(int user_id);

    public List<exchange_transactions_tbl> GetTransactionsFromAdminSide(int admin_id);

}

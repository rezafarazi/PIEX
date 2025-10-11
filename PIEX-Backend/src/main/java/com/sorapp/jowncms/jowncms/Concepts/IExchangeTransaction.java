package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.exchange_transactions_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;

import java.util.List;

public interface IExchangeTransaction
{

    public void AddNewTransaction(exchange_transactions_tbl transaction);

    public exchange_transactions_tbl GetTransaction(int transaction_id);

    public void GetSubmitTransaction(exchange_transactions_tbl transaction);

    public List<exchange_transactions_tbl> GetTransactionsFromUserSide(int user_id);

    public List<exchange_transactions_tbl> GetTransactionsFromReceiptCode(String receipt_code);

    public List<exchange_transactions_tbl> GetTransactions4LatestFromUserSide(int user_id);

    public List<exchange_transactions_tbl> GetTransactionsFromAdminSide(int admin_id);

    public List<exchange_transactions_tbl> GetTransactionsByOrderId(long order_id);

    public List<exchange_transactions_tbl> GetInPendingTransactions();

    public boolean GetCheckTransactionsCheckVerifedOrNot(long bank_account_id);

    public float GetAllInCheckTransactions(users_tbl user_id, String Currency);
}

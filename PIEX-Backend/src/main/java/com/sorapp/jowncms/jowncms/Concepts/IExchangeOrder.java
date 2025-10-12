package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.exchange_orders_backups_tbl;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;

import java.util.List;

public interface IExchangeOrder
{

    public exchange_orders_tbl AddNewOrder(exchange_orders_tbl NOrder);

    public exchange_orders_backups_tbl AddNewOrder(exchange_orders_backups_tbl NOrder);

    public exchange_orders_tbl UpdateOrder(exchange_orders_tbl UOrder);

    public List<exchange_orders_tbl> GetOrders(int user_id);

    public List<exchange_orders_tbl> GetUserOrders(int user_id);

    public List<exchange_orders_tbl> Get4LatestUserOrders(int user_id);

    public List<exchange_orders_tbl> GetSearch(String order_id);

    public List<exchange_orders_tbl> GetPendingList();

    public exchange_orders_tbl GetOrder(long order_id);

    public exchange_orders_tbl GetOrderByReceipt(String receipt_code);

    public exchange_orders_tbl GetOrderByBankAccountId(long exchange_account_id);

    public float GetSumBuyAllOrdersByCurrency(users_tbl user_id,String currency);

    public float GetSumSellAllOrdersByCurrency(users_tbl user_id,String currency);

    public int ToDayOrdersCountByStatus(String type);

}

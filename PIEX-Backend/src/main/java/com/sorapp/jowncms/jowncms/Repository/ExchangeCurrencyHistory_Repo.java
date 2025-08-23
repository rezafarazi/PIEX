package com.sorapp.jowncms.jowncms.Repository;

import com.sorapp.jowncms.jowncms.Models.exchange_currency_history_tbl;

public interface ExchangeCurrencyHistory_Repo
{

    public void GetAddNewHistory(String Data);

    public exchange_currency_history_tbl AddNewHistory(exchange_currency_history_tbl history);

    public exchange_currency_history_tbl GetLatestCurrencyData();

}

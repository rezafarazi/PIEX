package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.exchange_currency_history_tbl;

public interface IExchangeCurrencyHistory
{

    public void GetAddNewHistory(String Data,String SecondaryData);

    public exchange_currency_history_tbl AddNewHistory(exchange_currency_history_tbl history);

    public exchange_currency_history_tbl GetLatestCurrencyData();

}

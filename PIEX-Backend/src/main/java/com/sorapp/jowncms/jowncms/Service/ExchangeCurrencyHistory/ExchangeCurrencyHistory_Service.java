package com.sorapp.jowncms.jowncms.Service.ExchangeCurrencyHistory;

import com.sorapp.jowncms.jowncms.Models.exchange_currency_history_tbl;
import com.sorapp.jowncms.jowncms.Repository.ExchangeCurrencyHistory_Repo;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExchangeCurrencyHistory_Service implements ExchangeCurrencyHistory_Repo
{

    public static exchange_currency_history_tbl CurrencyList;

    @Autowired
    SessionFactory sessionFactory;


    @Override
    public void GetAddNewHistory(String Data)
    {
        try
        {
            //Get constract
            exchange_currency_history_tbl NExchange = new exchange_currency_history_tbl(
                    Data,
                    com.sorapp.jowncms.jowncms.Service.DateTime.DateTime.GetCurrentDateTime()
            );

            exchange_currency_history_tbl result = AddNewHistory(NExchange);

            //Get Fill Static variable every 10min
            CurrencyList = result;
        }
        catch (Exception e)
        {
            CurrencyList = GetLatestCurrencyData();
        }
    }

    public exchange_currency_history_tbl AddNewHistory(exchange_currency_history_tbl history)
    {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(history);
            session.getTransaction().commit();
        }
        return history;
    }

    @Override
    public exchange_currency_history_tbl GetLatestCurrencyData()
    {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_currency_history_tbl) session.createQuery("FROM exchange_currency_history_tbl History ORDER BY History.id desc").list().get(0);
        }
    }

}

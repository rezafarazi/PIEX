package com.sorapp.jowncms.jowncms.Repository;

import com.sorapp.jowncms.jowncms.Concepts.IExchangeAccount;
import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExchangeAccount_Repo implements IExchangeAccount
{

    @Autowired
    SessionFactory sessionFactory;

    @Override
    public exchange_account_tbl AddNewExchangeAccount(exchange_account_tbl NExchangeAccount)
    {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(NExchangeAccount);
            session.getTransaction().commit();

            return NExchangeAccount;
        }
    }

    @Override
    public exchange_account_tbl GetExchangeAccountById(long id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_account_tbl) session.createQuery("FROM exchange_account_tbl Account WHERE Account.id=:id").setParameter("id",id).list().get(0);
        }
    }

    @Override
    public exchange_account_tbl GetExchangeAccountByNumber(String Number) {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_account_tbl) session.createQuery("FROM exchange_account_tbl Account WHERE Account.account_number=:number").setParameter("number",Number).list().get(0);
        }
    }

    @Override
    public exchange_account_tbl GetExchangeAccountByClearNumber(String ClearNumber) {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_account_tbl) session.createQuery("FROM exchange_account_tbl Account WHERE Account.account_clear_code=:clearnumber").setParameter("clearnumber",ClearNumber).list().get(0);
        }
    }

    @Override
    public List<exchange_account_tbl> GetUserAccounts(int user_id) {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_account_tbl Account WHERE Account.user_id.id=:user_id").setParameter("user_id",user_id).list();
        }
    }

    @Override
    public List<exchange_account_tbl> GetSearchAccountFromAdmin(String Search)
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_account_tbl Account WHERE Account.account_title LIKE :Search OR Account.account_clear_code LIKE :Search OR Account.account_number LIKE :Search OR Account.account_user_name LIKE :Search").setParameter("Search","%"+Search+"%").list();
        }
    }

    @Override
    public exchange_account_tbl GetUpdateExchangeAccount(exchange_account_tbl NExchangeAccount) {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(NExchangeAccount);
            session.getTransaction().commit();

            return NExchangeAccount;
        }
    }



}

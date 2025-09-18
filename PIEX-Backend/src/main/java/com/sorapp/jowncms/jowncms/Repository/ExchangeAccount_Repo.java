package com.sorapp.jowncms.jowncms.Repository;

import com.sorapp.jowncms.jowncms.Concepts.IExchangeAccount;
import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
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
            return (exchange_account_tbl) session.createQuery("FROM exchange_account_tbl Account WHERE Account.e_transfer=:number").setParameter("number",Number).list().get(0);
        }
    }

    @Override
    public exchange_account_tbl GetExchangeAccountByClearNumber(String ClearNumber) {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_account_tbl) session.createQuery("FROM exchange_account_tbl Account WHERE Account.shaba=:clearnumber").setParameter("clearnumber",ClearNumber).list().get(0);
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
            return session.createQuery("FROM exchange_account_tbl Account WHERE Account.account_title LIKE :Search OR Account.shaba LIKE :Search OR Account.e_transfer LIKE :Search OR Account.account_user_name LIKE :Search").setParameter("Search","%"+Search+"%").list();
        }
    }

    @Override
    public List<exchange_account_tbl> GetWaitForCheckAccountFromAdmin()
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_account_tbl Account WHERE Account.account_status LIKE 'WaitForAdminCheck'").list();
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

    @Override
    public Float GetTopBalance(int user_id) {
        try(Session session=sessionFactory.openSession())
        {
            try
            {
                exchange_account_tbl result=(exchange_account_tbl) session.createQuery("FROM exchange_account_tbl Account WHERE Account.user_id.id=:user_id ORDER BY Account.account_balance")
                        .setParameter("user_id", user_id)
                        .list()
                        .get(0);

                return result.getAccount_balance();
            }
            catch (Exception e)
            {
            }
        }

        return Float.parseFloat("0.0");
    }

    @Override
    public Float GetTotalBalanceByUser(int user_id) {
        try(Session session = sessionFactory.openSession()) {
            try {
                Double result = (Double) session.createQuery(
                                "SELECT SUM(Account.account_balance) FROM exchange_account_tbl Account WHERE Account.user_id.id = :user_id")
                        .setParameter("user_id", user_id)
                        .uniqueResult();

                return result != null ? result.floatValue() : 0.0f;
            }
            catch (Exception e) {
                return 0.0f;
            }
        }
    }

    @Override
    public Float GetTotalBalanceByUserAndCurrency(int user_id, String currency_type) {
        try(Session session = sessionFactory.openSession()) {
            try {
                Double result = (Double) session.createQuery(
                                "SELECT SUM(Account.account_balance) FROM exchange_account_tbl Account " +
                                        "WHERE Account.user_id.id = :user_id AND Account.account_currency_type = :currency_type")
                        .setParameter("user_id", user_id)
                        .setParameter("currency_type", currency_type)
                        .uniqueResult();

                return result != null ? result.floatValue() : 0.0f;
            }
            catch (Exception e) {
                return 0.0f;
            }
        }
    }

    @Override
    public Float GetTotalBalance() {
        try(Session session = sessionFactory.openSession()) {
            try {
                Double result = (Double) session.createQuery(
                                "SELECT SUM(Account.account_balance) FROM exchange_account_tbl Account")
                        .uniqueResult();

                return result != null ? result.floatValue() : 0.0f;
            }
            catch (Exception e) {
                return 0.0f;
            }
        }
    }

    @Override
    public Float GetTotalBalanceByCurrency(String currency_type) {
        try(Session session = sessionFactory.openSession()) {
            try {
                Double result = (Double) session.createQuery(
                                "SELECT SUM(Account.account_balance) FROM exchange_account_tbl Account " +
                                        "WHERE Account.account_currency_type = :currency_type")
                        .setParameter("currency_type", currency_type)
                        .uniqueResult();

                return result != null ? result.floatValue() : 0.0f;
            }
            catch (Exception e) {
                return 0.0f;
            }
        }
    }

    @Override
    public List<exchange_account_tbl> GetAccountsWithBalanceGreaterThan(Float min_balance) {
        try(Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "FROM exchange_account_tbl Account WHERE Account.account_balance > :min_balance",
                            exchange_account_tbl.class)
                    .setParameter("min_balance", min_balance)
                    .list();
        }
        catch (Exception e) {
            return null;
        }
    }

    @Override
    public Long GetAccountCountByUser(int user_id)
    {
        try(Session session = sessionFactory.openSession()) {
            try {
                Long count = (Long) session.createQuery(
                                "SELECT COUNT(Account) FROM exchange_account_tbl Account WHERE Account.user_id.id = :user_id")
                        .setParameter("user_id", user_id)
                        .uniqueResult();

                return count != null ? count : 0L;
            }
            catch (Exception e) {
                return 0L;
            }
        }
    }

    @Override
    public float GetTotalBalanceByUserAndCurrencyForDate(long userId, String currencyType, String Month)
    {
        try(Session session = sessionFactory.openSession()) {
            try {
                Long count = (Long) session.createQuery(
                                "FROM exchange_account_tbl e WHERE e.user_id.id = :userId AND e.account_currency_type = :currencyType AND e.account_last_edit_datetime <= :date")
                        .setParameter("userId", userId)
                        .setParameter("currencyType", currencyType)
                        .setParameter("date", Month)
                        .uniqueResult();

                return count != null ? count : 0L;
            }
            catch (Exception e) {
                return 0L;
            }
        }
    }

    @Override
    public float GetUserSumBankBalanceByCurrency(int user_id, String Currency)
    {
        try (Session session = sessionFactory.openSession()) {
            List<exchange_account_tbl>transactionreslt = session.createQuery("FROM exchange_account_tbl e WHERE e.user_id.id = :userId AND e.account_currency_type = :currencyType")
                    .setParameter("userId", user_id)
                    .setParameter("currencyType", Currency)
                    .list();

            float result=0;
            for (int i = 0; i < transactionreslt.size(); i++) {
                result += transactionreslt.get(i).getAccount_balance();
            }

            return result;

        } catch (Exception e) {

        }
        return 0.0f;
    }

    @Override
    public boolean CheckVerifedBankBalance(int user_id, String Currency)
    {
        try(Session session=sessionFactory.openSession())
        {
            List<exchange_account_tbl> all_unverifed_accounts=
                    session.createQuery("FROM exchange_account_tbl Exchange WHERE Exchange.user_id.id = :user_id AND Exchange.account_currency_type LIKE :currency AND NOT Exchange.account_status LIKE 'Check' AND NOT Exchange.account_status LIKE 'Active' AND Exchange.account_balance != 0")
                            .setParameter("currency",Currency)
                            .setParameter("user_id",user_id)
                            .list();

            return (all_unverifed_accounts.size()>0)?true:false;
        }
    }


}

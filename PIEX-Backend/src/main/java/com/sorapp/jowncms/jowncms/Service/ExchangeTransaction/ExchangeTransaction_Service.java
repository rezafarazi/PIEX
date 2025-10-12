package com.sorapp.jowncms.jowncms.Service.ExchangeTransaction;

import com.sorapp.jowncms.jowncms.Models.exchange_transactions_tbl;
import com.sorapp.jowncms.jowncms.Concepts.IExchangeTransaction;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExchangeTransaction_Service implements IExchangeTransaction
{

    @Autowired
    SessionFactory sessionFactory;

    @Override
    public void AddNewTransaction(exchange_transactions_tbl transaction)
    {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(transaction);
            session.getTransaction().commit();
        }
    }

    @Override
    public exchange_transactions_tbl GetTransaction(int transaction_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_transactions_tbl) session.createQuery("FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.id=:id").setParameter("id",transaction_id).list().get(0);
        }
    }

    @Override
    public void GetSubmitTransaction(exchange_transactions_tbl transaction) {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(transaction);
            session.getTransaction().commit();
        }
    }

    @Override
    public List<exchange_transactions_tbl> GetTransactionsFromUserSide(int user_id) {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.user_id.id=:id").setParameter("id",user_id).list();
        }
    }

    @Override
    public List<exchange_transactions_tbl> GetTransactionsFromReceiptCode(String receipt_code)
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.receipt_code LIKE :code").setParameter("code",receipt_code).list();
        }
    }

    @Override
    public List<exchange_transactions_tbl> GetTransactions4LatestFromUserSide(int user_id) {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.user_id.id=:id ORDER BY EXCHANGE.id desc ")
                    .setMaxResults(4)
                    .setParameter("id",user_id)
                    .list();
        }
    }

    @Override
    public List<exchange_transactions_tbl> GetTransactionsFromAdminSide(int admin_id) {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.admin_id.id=:id").setParameter("id",admin_id).list();
        }
    }

    @Override
    public List<exchange_transactions_tbl> GetTransactionsByOrderId(long order_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.order_id.id=:order_id").setParameter("order_id",order_id).list();
        }
    }

    @Override
    public List<exchange_transactions_tbl> GetInPendingTransactions()
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.status LIKE '0'").list();
        }
    }

    @Override
    public boolean GetCheckTransactionsCheckVerifedOrNot(long bank_account_id) {
        try (Session session = sessionFactory.openSession()) {
            List<exchange_transactions_tbl> unverifiedTransactions = session.createQuery(
                            "FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.status = '0' " +
                                    "AND (EXCHANGE.order_id.account_id.id = :bank OR EXCHANGE.order_id.seller_account_id.id = :bank)")
                    .setParameter("bank", bank_account_id)
                    .list();

            // If there are any unverified transactions (status = '0'), return false
            if (unverifiedTransactions.size() > 0) {
                return false;
            }

        } catch (Exception e) {
            System.out.println("Error checking transactions: " + e.getMessage());
            e.printStackTrace();
        }

        // All transactions are verified (no status = '0' found)
        return true;
    }

    @Override
    public float GetAllInCheckTransactions(users_tbl user_id, String Currency) {

        try(Session session=sessionFactory.openSession())
        {
            Double result = session.createQuery(
                            "SELECT COALESCE(SUM(EXCHANGE.total_value), 0) FROM exchange_transactions_tbl EXCHANGE WHERE EXCHANGE.currency LIKE :currency AND EXCHANGE.status LIKE 'CHECK' AND EXCHANGE.user_id.id=:id",
                            Double.class)
                    .setParameter("id", user_id.getId())
                    .setParameter("currency", Currency)
                    .uniqueResult();

            return result != null ? result.floatValue() : 0.0f;
        }
    }

}

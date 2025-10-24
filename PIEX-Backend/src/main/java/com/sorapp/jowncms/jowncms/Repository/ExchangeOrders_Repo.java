package com.sorapp.jowncms.jowncms.Repository;

import com.sorapp.jowncms.jowncms.Concepts.IExchangeOrder;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_backups_tbl;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExchangeOrders_Repo implements IExchangeOrder
{
    @Autowired
    SessionFactory sessionFactory;

    @Override
    public exchange_orders_tbl AddNewOrder(exchange_orders_tbl NOrder)
    {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(NOrder);
            session.getTransaction().commit();

            return NOrder;
        }
    }

    @Override
    public exchange_orders_backups_tbl AddNewOrder(exchange_orders_backups_tbl NOrder) {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(NOrder);
            session.getTransaction().commit();

            return NOrder;
        }
    }

    @Override
    public exchange_orders_tbl UpdateOrder(exchange_orders_tbl UOrder) {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(UOrder);
            session.getTransaction().commit();

            return UOrder;
        }
    }

    @Override
    public List<exchange_orders_tbl> GetOrders(int user_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_orders_tbl WHERE payment_status LIKE 'Pending' AND (seller_user_id.id != :user_id OR user_id.id != :user_id)")
                    .setParameter("user_id", user_id)
                    .list();
        }
    }

    @Override
    public List<exchange_orders_tbl> GetUserOrders(int user_id) {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_orders_tbl Order WHERE Order.user_id.id=:user_id OR Order.seller_user_id.id=:user_id ORDER BY Order.id desc ").setParameter("user_id",user_id).list();
        }
    }

    @Override
    public List<exchange_orders_tbl> Get4LatestUserOrders(int user_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_orders_tbl Order WHERE Order.user_id.id=:user_id OR Order.seller_user_id.id=:user_id ORDER BY Order.id desc ")
                    .setMaxResults(4)
                    .setParameter("user_id",user_id)
                    .list();
        }
    }

    @Override
    public List<exchange_orders_tbl> GetSearch(String search) {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_orders_tbl Order WHERE Order.user_id.username LIKE :order_id OR Order.seller_user_id.username LIKE :order_id").setParameter("order_id","%"+search+"%").list();
        }
    }

    @Override
    public List<exchange_orders_tbl> GetPendingList() {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_orders_tbl Order WHERE Order.payment_status LIKE 'Pending' order by id desc").list();
        }
    }

    @Override
    public exchange_orders_tbl GetOrder(long order_id) {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_orders_tbl) session.createQuery("FROM exchange_orders_tbl Order WHERE Order.id=:order_id").setParameter("order_id",order_id).list().get(0);
        }
    }

    @Override
    public exchange_orders_tbl GetOrderByReceipt(String receipt_code) {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_orders_tbl) session.createQuery("FROM exchange_orders_tbl Order WHERE Order.seller_receipt_number LIKE :code OR Order.user_receipt_number LIKE :code").setParameter("code",receipt_code).list().get(0);
        }
    }

    @Override
    public exchange_orders_tbl GetOrderByBankAccountId(long exchange_account_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return (exchange_orders_tbl) session.createQuery("FROM exchange_orders_tbl Order WHERE Order.account_id.id=:exchange_account_id OR Order.seller_account_id.id=:exchange_account_id").setParameter("exchange_account_id",exchange_account_id).list().get(0);
        }
    }

    @Override
    public float GetSumBuyAllOrdersByCurrency(users_tbl user_id, String currency)
    {
        try (Session session = sessionFactory.openSession()) {
            if(currency.equals("CAD")) {
                List<exchange_orders_tbl> orderslst = session.createQuery("FROM exchange_orders_tbl Orders WHERE Orders.user_id.id = :userId AND Orders.payment_status LIKE 'Pending' AND Orders.currency_type = :currencyType")
                        .setParameter("userId", user_id.getId())
                        .setParameter("currencyType", currency)
                        .list();

                float result = 0;
                for(int i=0;i<orderslst.size();i++)
                {
                    //result+=(Float.parseFloat(orderslst.get(i).getMostpay_cad()) - Float.parseFloat(orderslst.get(i).getComission()+""));
                    result+=(Float.parseFloat(orderslst.get(i).getMostpay_cad()));
                }
                return result;
            }
            else{
                List<exchange_orders_tbl> orderslst = session.createQuery("FROM exchange_orders_tbl Orders WHERE Orders.user_id.id = :userId AND Orders.payment_status LIKE 'Pending' AND Orders.currency_type = :currencyType")
                        .setParameter("userId", user_id.getId())
                        .setParameter("currencyType", currency)
                        .list();

                float result = 0;
                for(int i=0;i<orderslst.size();i++)
                {
                    result+=(Float.parseFloat(orderslst.get(i).getMostpay_irr()) - Float.parseFloat(orderslst.get(i).getComission()+""));
                }
                return result;
            }
        } catch (Exception e) {
            return 0.0f;
        }
    }

    @Override
    public float GetSumSellAllOrdersByCurrency(users_tbl user_id, String currency) {
        try (Session session = sessionFactory.openSession()) {
            if(currency.equals("CAD")) {
                List<exchange_orders_tbl> orderslst = session.createQuery("FROM exchange_orders_tbl Orders WHERE Orders.seller_user_id.id = :userId AND Orders.payment_status LIKE 'Pending' AND Orders.currency_type = :currencyType")
                        .setParameter("userId", user_id.getId())
                        .setParameter("currencyType", currency)
                        .list();

                float result = 0;
                for(int i=0;i<orderslst.size();i++)
                {
                    //result+=(Float.parseFloat(orderslst.get(i).getMostpay_cad()) - Float.parseFloat(orderslst.get(i).getComission()+""));
                    result+=(Float.parseFloat(orderslst.get(i).getMostpay_cad()));
                }
                return result;
            }
            else {
                List<exchange_orders_tbl> orderslst = session.createQuery("FROM exchange_orders_tbl Orders WHERE Orders.seller_user_id.id = :userId AND Orders.payment_status LIKE 'Pending' AND Orders.currency_type = :currencyType")
                        .setParameter("userId", user_id.getId())
                        .setParameter("currencyType", currency)
                        .list();

                float result = 0;
                for(int i=0;i<orderslst.size();i++)
                {
                    result+=(Float.parseFloat(orderslst.get(i).getMostpay_irr()) - Float.parseFloat(orderslst.get(i).getComission()+""));
                }
                return result;
            }
        } catch (Exception e) {
            return 0.0f;
        }
    }

    @Override
    public int ToDayOrdersCountByStatus(String type)
    {
        try (Session session = sessionFactory.openSession())
        {
            String ToDay= DateTime.GetCurrentDateTime().split(" ")[0];

            List<exchange_orders_tbl> Orders = session.createQuery("FROM exchange_orders_tbl ORDERS WHERE ORDERS.opration LIKE :type AND ORDERS.edit_datetime LIKE '%"+ToDay+"%'")
                    .setParameter("type",type)
                    .list();

            return Orders.size();
        }
    }

}

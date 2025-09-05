package com.sorapp.jowncms.jowncms.Repository;

import com.sorapp.jowncms.jowncms.Concepts.IExchangeOrder;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_backups_tbl;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_tbl;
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
            return session.createQuery("FROM exchange_orders_tbl Order WHERE Order.payment_status LIKE 'Pending' AND Order.seller_user_id.id!=:user_id").setParameter("user_id",user_id).list();
        }
    }

    @Override
    public List<exchange_orders_tbl> GetUserOrders(int user_id) {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_orders_tbl Order WHERE Order.user_id.id=:user_id OR Order.seller_user_id.id=:user_id").setParameter("user_id",user_id).list();
        }
    }

    @Override
    public List<exchange_orders_tbl> Get4LatestUserOrders(int user_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM exchange_orders_tbl Order WHERE Order.user_id.id=:user_id ORDER BY Order.id desc ")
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

}

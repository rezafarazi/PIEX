package com.sorapp.jowncms.jowncms.Service.UserVerify;

import com.sorapp.jowncms.jowncms.Models.user_verify_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Models.userstype_tbl;
import com.sorapp.jowncms.jowncms.Repository.User_Verify_Repo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class UserVerify_Service implements User_Verify_Repo
{

    //Global variables
    @Autowired
    private SessionFactory sessionFactory;

    public UserVerify_Service(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Override
    public boolean CheckVerifyCode(String hash, int user_id)
    {
        try (Session session = sessionFactory.openSession())
        {
            // Check if verify code exists and matches
            Long count = (Long) session.createQuery(
                            "SELECT COUNT(*) FROM user_verify_tbl uv WHERE uv.user_id.id = :userId AND uv.hash_code = :hash")
                    .setParameter("userId", user_id)
                    .setParameter("hash", hash)
                    .uniqueResult();

            if (count != null && count > 0)
            {
                // Delete the verify code
                Transaction transaction = session.beginTransaction();
                try {
                    session.createQuery(
                                    "DELETE FROM user_verify_tbl uv WHERE uv.user_id.id = :userId AND uv.hash_code = :hash")
                            .setParameter("userId", user_id)
                            .setParameter("hash", hash)
                            .executeUpdate();

                    transaction.commit();
                    return true;
                } catch (Exception e) {
                    if (transaction != null) {
                        transaction.rollback();
                    }
                    return false;
                }
            }
            return false;
        }
    }

    @Override
    public void NewUserVerifyCode(String hash_code, users_tbl user_id)
    {
        Random rnd=new Random();

        user_verify_tbl NUser=new user_verify_tbl();
        NUser.setUser_id(user_id);
        NUser.setHash_code(hash_code);

        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(NUser);
            session.getTransaction().commit();
        }
    }

    @Override
    public void RemoveUserVerifyCode(users_tbl user_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.remove(session.createQuery("FROM user_verify_tbl WHERE user_verify_tbl.user_id.id=:user_id").setParameter("user_id",user_id).list());
            session.getTransaction().commit();
        }

    }

}

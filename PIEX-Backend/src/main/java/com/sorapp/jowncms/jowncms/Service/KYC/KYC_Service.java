package com.sorapp.jowncms.jowncms.Service.KYC;

import com.sorapp.jowncms.jowncms.Models.file_tbl;
import com.sorapp.jowncms.jowncms.Models.kyc_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Repository.KYC_Repo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class KYC_Service implements KYC_Repo
{
    //Global variables
    @Autowired
    private SessionFactory sessionFactory;


    public KYC_Service(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Override
    public void AddNewKYC(users_tbl user_id, String full_name, String brith_date, String sin, String ra, String phone, String email, String sex, file_tbl kycIdDoc, file_tbl kycAddressDoc, file_tbl kycSelfie)
    {
        try(Session session = sessionFactory.openSession())
        {
            kyc_tbl kyc=new kyc_tbl(full_name,brith_date,sin,
                    ra,phone,email,sex,
                    user_id,kycIdDoc,kycAddressDoc,kycSelfie);

            session.beginTransaction();
            session.save(kyc);
            session.getTransaction().commit();

        }
    }

    @Override
    public void AddNewKYC(kyc_tbl KYC) {
        try(Session session = sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(KYC);
            session.getTransaction().commit();

        }
    }

    @Override
    public kyc_tbl GetKYC(int kyc_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return (kyc_tbl) session.createQuery("FROM kyc_tbl kyc WHERE kyc.id=:kyc_id").setParameter("kyc_id",kyc_id).list().get(0);
        }
    }

    @Override
    public kyc_tbl GetKYCByUserId(int user_id)
    {
        try
        {
            try (Session session = sessionFactory.openSession()) {
                return (kyc_tbl) session.createQuery("FROM kyc_tbl kyc WHERE kyc.user_id.id=:user_id").setParameter("user_id", user_id).list().get(0);
            }
        }
        catch (Exception e)
        {

        }
        return new kyc_tbl(null,null,null,null,null,null,null,null,null,null,null,null);
    }

    @Override
    public int CheckExistKYC(int user_id)
    {
        try(Session session=sessionFactory.openSession())
        {
            List<kyc_tbl> kycList = session.createQuery("FROM kyc_tbl kyc WHERE kyc.user_id.id=:user_id ").setParameter("user_id",user_id).list();

            if(kycList.size()<=0)
            {
                return 0;
            }
            else
            {
                return kycList.get(0).getId();
            }
        }
    }

    @Override
    public void UpdateKYC(kyc_tbl kyc_data)
    {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(kyc_data);
            session.getTransaction().commit();
        }
    }

}

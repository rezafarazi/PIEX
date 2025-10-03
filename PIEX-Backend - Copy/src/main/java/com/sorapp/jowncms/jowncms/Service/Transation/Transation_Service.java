package com.sorapp.jowncms.jowncms.Service.Transation;

import com.sorapp.jowncms.jowncms.Models.orders_tbl;
import com.sorapp.jowncms.jowncms.Models.transcation_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Concepts.ITranscation;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Transation_Service implements ITranscation
{

    //Global variables
    @Autowired
    private SessionFactory sessionFactory;


    @Override
    public List<transcation_tbl> GetAllTransations()
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM transcation_tbl").list();
        }
    }

}

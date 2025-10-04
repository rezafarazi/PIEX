package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.orders_tbl;
import com.sorapp.jowncms.jowncms.Models.transcation_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;

import java.util.List;

public interface ITranscation
{

    //Get All Transaction
    public List<transcation_tbl> GetAllTransations();

}

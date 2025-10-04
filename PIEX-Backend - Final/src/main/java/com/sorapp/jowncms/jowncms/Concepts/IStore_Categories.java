package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.store_categories_tbl;

import java.util.List;

public interface IStore_Categories
{

    //Get Category
    public store_categories_tbl GetCategory(int id);

    //Get Categories
    public List<store_categories_tbl> GetCategories();

    //Insert Cateogry
    public store_categories_tbl NewCategory(String title, int root_cat_id, String icon_address, String datetime, String castom_link, String visible, String delete_flag);

    //Update Category
    public store_categories_tbl UpdateCategory(int id,String title,int root_cat_id,String icon_address,String castom_link,String visible,String delete_flag);

    //Remove Category
    public void RemoveCategory(int id);


}

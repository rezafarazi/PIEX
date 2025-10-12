package com.sorapp.jowncms.jowncms.Models;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sorapp.jowncms.jowncms.Service.Spliter.Spliter_Service;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.Nullable;
import javax.persistence.*;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONArray;

import java.util.Map;
import java.util.Collections;

@Entity
@Table(name = "exchange_account_tbls")
@Getter
@Setter
public class exchange_account_tbl
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(name = "account_title")
    String account_title;

    @Column(name = "e_transfer")
    String e_transfer;

    @Column(name = "shaba")
    String shaba;

    @Column(name = "account_location")
    String account_location;

    @Column(name = "account_user_name")
    String account_user_name;

    @Column(name = "account_status")
    String account_status;

    @Column(name = "account_submit_datetime")
    String account_submit_datetime;

    @Column(name = "account_currency_type")
    String account_currency_type;

    @Column(name = "account_last_edit_datetime")
    String account_last_edit_datetime;

    @Column(name = "account_balance")
    float account_balance;

    @Nullable
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    String receipt_code;

    @ManyToOne
    @JoinColumn(name = "user_id")
    users_tbl user_id;

    public exchange_account_tbl() {
    }

    public exchange_account_tbl(long id, String account_title, String e_transfer, String shaba, String account_location, String account_user_name, String account_status, String account_submit_datetime, String account_currency_type, String account_last_edit_datetime, float account_balance, users_tbl user_id) {
        this.id = id;
        this.account_title = account_title;
        this.e_transfer = e_transfer;
        this.shaba = shaba;
        this.account_location = account_location;
        this.account_user_name = account_user_name;
        this.account_status = account_status;
        this.account_submit_datetime = account_submit_datetime;
        this.account_currency_type = account_currency_type;
        this.account_last_edit_datetime = account_last_edit_datetime;
        this.account_balance = account_balance;
        this.user_id = user_id;
    }

    public exchange_account_tbl(String account_title, String e_transfer, String shaba, String account_location, String account_user_name, String account_status, String account_submit_datetime, String account_currency_type, String account_last_edit_datetime, float account_balance, users_tbl user_id) {
        this.account_title = account_title;
        this.e_transfer = e_transfer;
        this.shaba = shaba;
        this.account_location = account_location;
        this.account_user_name = account_user_name;
        this.account_status = account_status;
        this.account_submit_datetime = account_submit_datetime;
        this.account_currency_type = account_currency_type;
        this.account_last_edit_datetime = account_last_edit_datetime;
        this.account_balance = account_balance;
        this.user_id = user_id;
    }


    public String getAccount_balance_string()
    {
        if(getAccount_currency_type().equals("CAD"))
        {
            return Spliter_Service.formatNumberWithCommas(account_balance)+".00";
        }
        else
        {
            return Spliter_Service.formatNumberWithCommas(account_balance);
        }
    }


    public int getAccount_balance_string2() {
        NumberFormat format = NumberFormat.getInstance();
        try {
            return format.parse(account_balance+"").intValue();
        } catch (ParseException e) {
            return 0;
        }
    }


    public JSONArray getReceipt_code2()
    {
//        System.out.println(receipt_code.toString());
        JSONArray Result=new JSONArray(receipt_code.toString());
//        System.out.println("Count is : "+Result.length());
        return Result;
    }


}

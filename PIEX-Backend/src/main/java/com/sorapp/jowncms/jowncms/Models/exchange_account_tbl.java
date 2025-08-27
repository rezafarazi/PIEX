package com.sorapp.jowncms.jowncms.Models;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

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

    @Column(name = "account_number")
    String account_number;

    @Column(name = "account_clear_code")
    String account_clear_code;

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
    String account_balance;

    @ManyToOne
    @JoinColumn(name = "user_id")
    users_tbl user_id;

    public exchange_account_tbl() {
    }

    public exchange_account_tbl(long id, String account_title, String account_number, String account_clear_code, String account_location, String account_user_name, String account_status, String account_submit_datetime, String account_currency_type, String account_last_edit_datetime, String account_balance, users_tbl user_id) {
        this.id = id;
        this.account_title = account_title;
        this.account_number = account_number;
        this.account_clear_code = account_clear_code;
        this.account_location = account_location;
        this.account_user_name = account_user_name;
        this.account_status = account_status;
        this.account_submit_datetime = account_submit_datetime;
        this.account_currency_type = account_currency_type;
        this.account_last_edit_datetime = account_last_edit_datetime;
        this.account_balance = account_balance;
        this.user_id = user_id;
    }

    public exchange_account_tbl(String account_title, String account_number, String account_clear_code, String account_location, String account_user_name, String account_status, String account_submit_datetime, String account_currency_type, String account_last_edit_datetime, String account_balance, users_tbl user_id) {
        this.account_title = account_title;
        this.account_number = account_number;
        this.account_clear_code = account_clear_code;
        this.account_location = account_location;
        this.account_user_name = account_user_name;
        this.account_status = account_status;
        this.account_submit_datetime = account_submit_datetime;
        this.account_currency_type = account_currency_type;
        this.account_last_edit_datetime = account_last_edit_datetime;
        this.account_balance = account_balance;
        this.user_id = user_id;
    }
}

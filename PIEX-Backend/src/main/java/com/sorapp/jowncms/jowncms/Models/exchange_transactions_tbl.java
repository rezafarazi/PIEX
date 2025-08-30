package com.sorapp.jowncms.jowncms.Models;

import javax.annotation.Nullable;
import javax.persistence.*;

@Entity
@Table(name = "exchange_transactions_tbls")
public class exchange_transactions_tbl
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String datetime;

    @Nullable
    String submit_datetime;

    String currency;

    float exchange_rate;

    float total_value;

    String status;

    String payment_method;

    @ManyToOne
    @JoinColumn(name = "user_id")
    users_tbl user_id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    exchange_orders_tbl order_id;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    @Nullable
    users_tbl admin_id;

    public exchange_transactions_tbl(String datetime, @Nullable String submit_datetime, String currency, float exchange_rate, float total_value, String status, String payment_method, users_tbl user_id, @Nullable users_tbl admin_id) {
        this.datetime = datetime;
        this.submit_datetime = submit_datetime;
        this.currency = currency;
        this.exchange_rate = exchange_rate;
        this.total_value = total_value;
        this.status = status;
        this.payment_method = payment_method;
        this.user_id = user_id;
        this.admin_id = admin_id;
    }


    public exchange_transactions_tbl(int id, String datetime, @Nullable String submit_datetime, String currency, float exchange_rate, float total_value, String status, String payment_method, users_tbl user_id, @Nullable users_tbl admin_id) {
        this.id = id;
        this.datetime = datetime;
        this.submit_datetime = submit_datetime;
        this.currency = currency;
        this.exchange_rate = exchange_rate;
        this.total_value = total_value;
        this.status = status;
        this.payment_method = payment_method;
        this.user_id = user_id;
        this.admin_id = admin_id;
    }


    public exchange_transactions_tbl(String datetime, @Nullable String submit_datetime, String currency, float exchange_rate, float total_value, String status, String payment_method, users_tbl user_id, exchange_orders_tbl order_id, @Nullable users_tbl admin_id) {
        this.datetime = datetime;
        this.submit_datetime = submit_datetime;
        this.currency = currency;
        this.exchange_rate = exchange_rate;
        this.total_value = total_value;
        this.status = status;
        this.payment_method = payment_method;
        this.user_id = user_id;
        this.order_id = order_id;
        this.admin_id = admin_id;
    }



    public exchange_transactions_tbl() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    @Nullable
    public String getSubmit_datetime() {
        return submit_datetime;
    }

    public void setSubmit_datetime(@Nullable String submit_datetime) {
        this.submit_datetime = submit_datetime;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public float getExchange_rate() {
        return exchange_rate;
    }

    public void setExchange_rate(float exchange_rate) {
        this.exchange_rate = exchange_rate;
    }

    public float getTotal_value() {
        return total_value;
    }

    public void setTotal_value(float total_value) {
        this.total_value = total_value;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPayment_method() {
        return payment_method;
    }

    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }

    public users_tbl getUser_id() {
        return user_id;
    }

    public void setUser_id(users_tbl user_id) {
        this.user_id = user_id;
    }

    @Nullable
    public users_tbl getAdmin_id() {
        return admin_id;
    }

    public void setAdmin_id(@Nullable users_tbl admin_id) {
        this.admin_id = admin_id;
    }
}

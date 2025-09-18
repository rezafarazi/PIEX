package com.sorapp.jowncms.jowncms.Models;

import lombok.Getter;
import lombok.Setter;

import javax.annotation.Nullable;
import javax.persistence.*;

@Entity
@Table(name = "exchange_orders_tbl")
@Getter
@Setter
public class exchange_orders_tbl
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String opration;

    String currency_type;

    float total_value;

    String payment_status;

    String submit_datetime;

    String edit_datetime;

    @Nullable
    float comission;

    String value_when_sell;

    boolean transaction_status;

    @ManyToOne
    @Nullable
    @JoinColumn(name = "user_id")
    users_tbl user_id;

    @ManyToOne
    @JoinColumn(name = "seller_user_id")
    users_tbl seller_user_id;

    @ManyToOne
    @Nullable
    @JoinColumn(name = "account_id")
    exchange_account_tbl account_id;

    @ManyToOne
    @JoinColumn(name = "seller_account_id")
    exchange_account_tbl seller_account_id;

    @ManyToOne
    @Nullable
    @JoinColumn(name = "last_user_changer")
    users_tbl last_user_changer;

    @ManyToOne
    @Nullable
    @JoinColumn(name = "seller_receipt_id")
    file_tbl seller_receipt_id;

    @Nullable
    String seller_receipt_number;

    @Nullable
    boolean seller_receipt_status;

    @ManyToOne
    @Nullable
    @JoinColumn(name = "user_receipt_id")
    file_tbl user_receipt_id;

    @Nullable
    String user_receipt_number;

    @Nullable
    boolean user_receipt_status;

    String mostpay_cad;

    String mostpay_irr;

    public exchange_orders_tbl(long id, String opration, String currency_type, float total_value, String payment_status, String submit_datetime, String edit_datetime, users_tbl user_id, exchange_account_tbl account_id) {
        this.id = id;
        this.opration = opration;
        this.currency_type = currency_type;
        this.total_value = total_value;
        this.payment_status = payment_status;
        this.submit_datetime = submit_datetime;
        this.edit_datetime = edit_datetime;
        this.user_id = user_id;
        this.account_id = account_id;
    }

    public exchange_orders_tbl(String opration, String currency_type, float total_value, String payment_status, String submit_datetime, String edit_datetime, users_tbl seller_user_id, exchange_account_tbl seller_account_id,String value_when_sell,boolean transaction_status) {
        this.opration = opration;
        this.currency_type = currency_type;
        this.total_value = total_value;
        this.payment_status = payment_status;
        this.submit_datetime = submit_datetime;
        this.edit_datetime = edit_datetime;
        this.seller_user_id = seller_user_id;
        this.seller_account_id = seller_account_id;
        this.value_when_sell=value_when_sell;
        this.transaction_status=transaction_status;
    }

    public exchange_orders_tbl(String opration, String currency_type, float total_value, String payment_status, String submit_datetime, String edit_datetime, users_tbl seller_user_id, exchange_account_tbl seller_account_id,String value_when_sell,boolean transaction_status,float commission_value,file_tbl seller_receipt_status,String mostpay_cad,String mostpay_irr) {
        this.opration = opration;
        this.currency_type = currency_type;
        this.total_value = total_value;
        this.payment_status = payment_status;
        this.submit_datetime = submit_datetime;
        this.edit_datetime = edit_datetime;
        this.seller_user_id = seller_user_id;
        this.seller_account_id = seller_account_id;
        this.seller_receipt_id = seller_receipt_status;
        this.value_when_sell=value_when_sell;
        this.transaction_status=transaction_status;
        this.comission = commission_value;
        this.mostpay_cad = mostpay_cad;
        this.mostpay_irr = mostpay_irr;
    }


    public exchange_orders_tbl(String opration, String currency_type, float total_value, String payment_status, String submit_datetime, String edit_datetime, users_tbl user_id, exchange_account_tbl account_id,String value_when_sell,boolean transaction_status,exchange_account_tbl seller_account_id) {
        this.opration = opration;
        this.currency_type = currency_type;
        this.total_value = total_value;
        this.payment_status = payment_status;
        this.submit_datetime = submit_datetime;
        this.edit_datetime = edit_datetime;
        this.user_id = user_id;
        this.account_id = account_id;
        this.value_when_sell=value_when_sell;
        this.transaction_status=transaction_status;
        this.seller_account_id=seller_account_id;
    }

    public exchange_orders_tbl(String opration, String currency_type, float total_value, String payment_status, String submit_datetime, String edit_datetime, float comission, String value_when_sell, boolean transaction_status, @Nullable users_tbl user_id, users_tbl seller_user_id, @Nullable exchange_account_tbl account_id, exchange_account_tbl seller_account_id, @Nullable users_tbl last_user_changer, @Nullable file_tbl seller_receipt_id, boolean seller_receipt_status, @Nullable file_tbl user_receipt_id, boolean user_receipt_status) {
        this.opration = opration;
        this.currency_type = currency_type;
        this.total_value = total_value;
        this.payment_status = payment_status;
        this.submit_datetime = submit_datetime;
        this.edit_datetime = edit_datetime;
        this.comission = comission;
        this.value_when_sell = value_when_sell;
        this.transaction_status = transaction_status;
        this.user_id = user_id;
        this.seller_user_id = seller_user_id;
        this.account_id = account_id;
        this.seller_account_id = seller_account_id;
        this.last_user_changer = last_user_changer;
        this.seller_receipt_id = seller_receipt_id;
        this.seller_receipt_status = seller_receipt_status;
        this.user_receipt_id = user_receipt_id;
        this.user_receipt_status = user_receipt_status;
    }
    public exchange_orders_tbl(){

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getOpration() {
        return opration;
    }

    public void setOpration(String opration) {
        this.opration = opration;
    }

    public String getCurrency_type() {
        return currency_type;
    }

    public void setCurrency_type(String currency_type) {
        this.currency_type = currency_type;
    }

    public float getTotal_value() {
        return total_value;
    }

    public void setTotal_value(float total_value) {
        this.total_value = total_value;
    }

    public String getPayment_status() {
        return payment_status;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }

    public String getSubmit_datetime() {
        return submit_datetime;
    }

    public void setSubmit_datetime(String submit_datetime) {
        this.submit_datetime = submit_datetime;
    }

    public String getEdit_datetime() {
        return edit_datetime;
    }

    public void setEdit_datetime(String edit_datetime) {
        this.edit_datetime = edit_datetime;
    }

    public float getComission() {
        return comission;
    }

    public void setComission(float comission) {
        this.comission = comission;
    }

    public String getValue_when_sell() {
        return value_when_sell;
    }

    public void setValue_when_sell(String value_when_sell) {
        this.value_when_sell = value_when_sell;
    }

    public boolean isTransaction_status() {
        return transaction_status;
    }

    public void setTransaction_status(boolean transaction_status) {
        this.transaction_status = transaction_status;
    }

    @Nullable
    public users_tbl getUser_id() {
        return user_id;
    }

    public void setUser_id(@Nullable users_tbl user_id) {
        this.user_id = user_id;
    }

    public users_tbl getSeller_user_id() {
        return seller_user_id;
    }

    public void setSeller_user_id(users_tbl seller_user_id) {
        this.seller_user_id = seller_user_id;
    }

    @Nullable
    public exchange_account_tbl getAccount_id() {
        return account_id;
    }

    public void setAccount_id(@Nullable exchange_account_tbl account_id) {
        this.account_id = account_id;
    }

    public exchange_account_tbl getSeller_account_id() {
        return seller_account_id;
    }

    public void setSeller_account_id(exchange_account_tbl seller_account_id) {
        this.seller_account_id = seller_account_id;
    }

    @Nullable
    public users_tbl getLast_user_changer() {
        return last_user_changer;
    }

    public void setLast_user_changer(@Nullable users_tbl last_user_changer) {
        this.last_user_changer = last_user_changer;
    }

    @Nullable
    public file_tbl getSeller_receipt_id() {
        return seller_receipt_id;
    }

    public void setSeller_receipt_id(@Nullable file_tbl seller_receipt_id) {
        this.seller_receipt_id = seller_receipt_id;
    }

    public boolean isSeller_receipt_status() {
        return seller_receipt_status;
    }

    public void setSeller_receipt_status(boolean seller_receipt_status) {
        this.seller_receipt_status = seller_receipt_status;
    }

    @Nullable
    public file_tbl getUser_receipt_id() {
        return user_receipt_id;
    }

    public void setUser_receipt_id(@Nullable file_tbl user_receipt_id) {
        this.user_receipt_id = user_receipt_id;
    }

    public boolean isUser_receipt_status() {
        return user_receipt_status;
    }

    public void setUser_receipt_status(boolean user_receipt_status) {
        this.user_receipt_status = user_receipt_status;
    }

    public String getMostpay_cad() {
        return mostpay_cad;
    }

    public void setMostpay_cad(String mostpay_cad) {
        this.mostpay_cad = mostpay_cad;
    }

    public String getMostpay_irr() {
        return mostpay_irr;
    }

    public void setMostpay_irr(String mostpay_irr) {
        this.mostpay_irr = mostpay_irr;
    }
}

package com.sorapp.jowncms.jowncms.Models;

import com.sorapp.jowncms.jowncms.Service.Spliter.Spliter_Service;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.Nullable;
import javax.persistence.*;

@Entity
@Table(name = "exchange_transactions_tbls")
@Getter
@Setter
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

    @Nullable
    String receipt_code;

    @Nullable
    String discription;

    @Nullable
    String eq_cad;

    @Nullable
    String eq_irr;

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


    public String getDatetimeSPL() {
        return datetime.split(" ")[0];
    }

    public String gettotalvalue()
    {
        if(getCurrency().equals("CAD"))
        {
            return Spliter_Service.formatNumberWithCommas(total_value)+".00";
        }
        else
        {
            return Spliter_Service.formatNumberWithCommas(total_value);
        }
    }


    @Nullable
    public String getDiscription() {

        if(discription==null)
        {
            return "-";
        }
        else if(discription.isEmpty())
        {
            return "-";
        }
        else
        {
            return discription;
        }

    }
}

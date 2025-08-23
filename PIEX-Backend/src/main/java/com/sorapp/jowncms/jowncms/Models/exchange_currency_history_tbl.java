package com.sorapp.jowncms.jowncms.Models;

import javax.persistence.*;

@Entity
@Table(name = "exchange_currency_history_tbls")
public class exchange_currency_history_tbl
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(name = "currency",length = 4096)
    String currency;

    @Column(name = "datetime")
    String datetime;

    public exchange_currency_history_tbl(String currency, String datetime) {
        this.currency = currency;
        this.datetime = datetime;
    }

    public exchange_currency_history_tbl() {

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }
}

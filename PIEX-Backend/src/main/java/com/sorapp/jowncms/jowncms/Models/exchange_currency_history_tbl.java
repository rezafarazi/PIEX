package com.sorapp.jowncms.jowncms.Models;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Setter
@Getter
@Entity
@Table(name = "exchange_currency_history_tbls")
public class exchange_currency_history_tbl
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(name = "currency",length = 4096)
    String currency;

    @Column(name = "secondarycurrency",length = 8200)
    String secondarycurrency;

    @Column(name = "datetime")
    String datetime;

    public exchange_currency_history_tbl(String currency, String secondarycurrency, String datetime) {
        this.currency = currency;
        this.secondarycurrency = secondarycurrency;
        this.datetime = datetime;
    }

    public exchange_currency_history_tbl() {
    }
}

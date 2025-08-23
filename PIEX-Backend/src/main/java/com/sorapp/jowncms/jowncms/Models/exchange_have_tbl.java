package com.sorapp.jowncms.jowncms.Models;

import javax.persistence.*;

@Entity
@Table(name = "exchange_have_tbls")
public class exchange_have_tbl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String currency_type;

    float currency_value;

    float currency_rate;

    String payment_status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    users_tbl user_id;

}

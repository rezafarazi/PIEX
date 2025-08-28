package com.sorapp.jowncms.jowncms.DTO;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;

@Getter
@Setter
public class ExchnageBankAccountDTO
{

    long id;

    String account_title;

    String account_number;

    String account_clear_code;

    String account_location;

    String account_user_name;

    String account_status;

    String account_submit_datetime;

    String account_currency_type;

    String account_last_edit_datetime;

    String account_balance;

    public ExchnageBankAccountDTO(long id, String account_title, String account_number, String account_clear_code, String account_location, String account_user_name, String account_status, String account_submit_datetime, String account_currency_type, String account_last_edit_datetime, String account_balance) {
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
    }
}

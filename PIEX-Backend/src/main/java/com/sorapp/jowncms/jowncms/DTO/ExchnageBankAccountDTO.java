package com.sorapp.jowncms.jowncms.DTO;

import com.sorapp.jowncms.jowncms.Models.exchange_account_tbl;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;

@Getter
@Setter
public class ExchnageBankAccountDTO
{

    long id;

    String account_title;

    String e_transfer;

    String shaba;

    String account_location;

    String account_user_name;

    String account_status;

    String account_submit_datetime;

    String account_currency_type;

    String account_last_edit_datetime;

    float account_balance;

    public ExchnageBankAccountDTO(long id, String account_title, String e_transfer, String shaba, String account_location, String account_user_name, String account_status, String account_submit_datetime, String account_currency_type, String account_last_edit_datetime, float account_balance) {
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
    }

    public ExchnageBankAccountDTO(exchange_account_tbl AccountData) {
        this.id = AccountData.getId();
        this.account_title = AccountData.getAccount_title();
        this.e_transfer = AccountData.getE_transfer();
        this.shaba = AccountData.getShaba();
        this.account_location = AccountData.getAccount_location();
        this.account_user_name = AccountData.getAccount_user_name();
        this.account_status = AccountData.getAccount_status();
        this.account_submit_datetime = AccountData.getAccount_submit_datetime();
        this.account_currency_type = AccountData.getAccount_currency_type();
        this.account_last_edit_datetime = AccountData.getAccount_last_edit_datetime();
        this.account_balance = AccountData.getAccount_balance();
    }
}

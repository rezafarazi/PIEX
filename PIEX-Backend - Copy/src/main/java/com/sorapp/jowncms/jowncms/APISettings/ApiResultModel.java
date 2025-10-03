package com.sorapp.jowncms.jowncms.APISettings;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiResultModel
{
    String status;
    String status_message;
    String Data;

    public ApiResultModel(String status, String status_message, String data) {
        this.status = status;
        this.status_message = status_message;
        Data = data;
    }

    public ApiResultModel(String status, String status_message) {
        this.status = status;
        this.status_message = status_message;
    }
}

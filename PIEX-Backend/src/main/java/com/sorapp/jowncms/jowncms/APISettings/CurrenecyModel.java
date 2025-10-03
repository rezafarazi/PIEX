package com.sorapp.jowncms.jowncms.APISettings;

import com.sorapp.jowncms.jowncms.Service.Spliter.Spliter_Service;
import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

@Getter
@Setter
public class CurrenecyModel
{
    String slug;
    String name;
    String sell;
    String buy;
    String dolar_rate;
    String open;
    String high;
    String low;
    String dayChange;
    String updated_at;

    public CurrenecyModel(JSONObject INPJ)
    {
        this.slug = INPJ.get("slug").toString();
        this.name = INPJ.get("name").toString();
        this.sell = INPJ.get("sell").toString();
        this.buy = INPJ.get("buy").toString();
        this.dolar_rate = INPJ.get("dolar_rate").toString();
        this.open = INPJ.get("open").toString();
        this.high = INPJ.get("high").toString();
        this.low = INPJ.get("low").toString();
        this.dayChange = INPJ.get("dayChange").toString();
        this.updated_at = INPJ.get("updated_at").toString();
    }

    public CurrenecyModel(String slug, String name, String sell, String buy, String dolar_rate, String open, String high, String low, String dayChange, String updated_at) {
        this.slug = slug;
        this.name = name;
        this.sell = sell;
        this.buy = buy;
        this.dolar_rate = dolar_rate;
        this.open = open;
        this.high = high;
        this.low = low;
        this.dayChange = dayChange;
        this.updated_at = updated_at;
    }

    public String getSell()
    {
        return Spliter_Service.formatNumberWithCommas(Long.parseLong(sell));
    }

    public String SplHigh()
    {
        return Spliter_Service.formatNumberWithCommas(Long.parseLong(high));
    }

    public String SplLow()
    {
        return Spliter_Service.formatNumberWithCommas(Long.parseLong(low));
    }

    public String getBuy() {
        return Spliter_Service.formatNumberWithCommas(Long.parseLong(buy));
    }

    public String getUpdatedat()
    {
        return updated_at.split(" ")[1];
    }

}

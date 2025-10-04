package com.sorapp.jowncms.jowncms.Schedule;

import com.sorapp.jowncms.jowncms.APISettings.CurreneciesModel;
import com.sorapp.jowncms.jowncms.Service.ExchangeCurrencyHistory.ExchangeCurrencyHistory_Service;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class CurrencyHistorySchedule
{

    @Autowired
    ExchangeCurrencyHistory_Service ExchangeCurrencyHistoryService;

    @Value("${CurrencyAPI}")
    String CURRENCY_API_ADDR;


    @Scheduled(fixedRate = 600000)
    public void GetCurrencyHistory()
    {
        try
        {
            //Get Httpclient
            HttpClient http=HttpClient.newHttpClient();
            HttpRequest http_rquest=HttpRequest.newBuilder()
                    .uri(URI.create(CURRENCY_API_ADDR))
                    .header("Accept","application/json")
                    .GET()
                    .build();

            HttpResponse<String> CurrencyResponse=http.send(
                    http_rquest,
                    HttpResponse.BodyHandlers.ofString()
            );


            if(CurrencyResponse.statusCode()==200)
            {
                JSONObject ResponseJson = new JSONObject(CurrencyResponse.body().toString());

                //Concast json to model
                CurreneciesModel Cmod=new CurreneciesModel(ResponseJson.toString());

                JSONObject Rates=new JSONObject();
                Rates.put("IRR",Cmod.getCad().getSell().toString().replace(",",""));
                Rates.put("USD",Cmod.getUsd().getSell().toString().replace(",",""));
                Rates.put("TRY",Cmod.getTryy().getSell().toString().replace(",",""));
                Rates.put("AED",Cmod.getAed().getSell().toString().replace(",",""));
//                Rates.put("CAD",Cmod.getCad().getSell());

                ExchangeCurrencyHistoryService.GetAddNewHistory(Rates.toString(),ResponseJson.toString());
            }
        }
        catch (Exception e)
        {
            System.err.println("Error in Currency History : "+e.getMessage());
        }
    }

}

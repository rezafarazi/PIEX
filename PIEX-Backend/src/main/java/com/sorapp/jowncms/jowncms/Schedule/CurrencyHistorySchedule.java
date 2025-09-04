package com.sorapp.jowncms.jowncms.Schedule;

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
                    .uri(URI.create(CURRENCY_API_ADDR+"/CAD"))
                    .header("Accept","application/json")
                    .GET()
                    .build();

            HttpResponse<String> CurrencyResponse=http.send(
                    http_rquest,
                    HttpResponse.BodyHandlers.ofString()
            );


            HttpClient http2=HttpClient.newHttpClient();
            HttpRequest http_rquest2=HttpRequest.newBuilder()
                    .uri(URI.create(CURRENCY_API_ADDR+"/IRR"))
                    .header("Accept","application/json")
                    .GET()
                    .build();

            HttpResponse<String> CurrencyResponse2=http2.send(
                    http_rquest2,
                    HttpResponse.BodyHandlers.ofString()
            );

            if(CurrencyResponse.statusCode()==200)
            {
                JSONObject ResponseJson = new JSONObject(CurrencyResponse.body().toString());
                JSONObject ResponseJson2 = new JSONObject(CurrencyResponse2.body().toString());

                //Get add currency history to database
                String rates=ResponseJson.get("rates").toString();
                String rates2=ResponseJson2.get("rates").toString();

                ExchangeCurrencyHistoryService.GetAddNewHistory(rates,rates2);
            }
        }
        catch (Exception e)
        {
            System.err.println("Error in Currency History : "+e.getMessage());
        }
    }

}

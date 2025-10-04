package com.sorapp.jowncms.jowncms.Controllers.Api;


import com.sorapp.jowncms.jowncms.APISettings.ApiResultModel;
import com.sorapp.jowncms.jowncms.Service.ExchangeCurrencyHistory.ExchangeCurrencyHistory_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class AppExchangeHistoryController
{

    @Autowired
    ExchangeCurrencyHistory_Service ExchangeCurrencyHistoryService;


    @GetMapping("/CAD")
    public ResponseEntity<?> CADHistory()
    {
        return ResponseEntity.ok(new ApiResultModel(
                "200",
                "OK",
                ExchangeCurrencyHistoryService.GetLatestCurrencyData().getCurrency()
                )
        );
    }



    @GetMapping("/IRR")
    public ResponseEntity<?> IRRHistory()
    {
        return ResponseEntity.ok(new ApiResultModel(
                        "200",
                        "OK",
                        ExchangeCurrencyHistoryService.GetLatestCurrencyData().getSecondarycurrency()
                )
        );
    }

}

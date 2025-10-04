package com.sorapp.jowncms.jowncms.Controllers.Api;

import com.sorapp.jowncms.jowncms.Service.Setting.Setting_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class AppSettingsController
{

    @Autowired
    Setting_Service SettingService;

    @GetMapping("/Settings")
    public ResponseEntity<?> Settings()
    {
        Map<String,String> Result=new HashMap<>();
        Result.put("status","200");
        Result.put("status_message","OK");
        Result.put("data",SettingService.GetSetting().getParametrs());
        return ResponseEntity.status(HttpStatus.OK).body(Result);
    }

}

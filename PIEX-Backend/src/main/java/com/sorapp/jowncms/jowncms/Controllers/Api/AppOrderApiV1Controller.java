package com.sorapp.jowncms.jowncms.Controllers.Api;

import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class AppOrderApiV1Controller
{

    @Autowired
    EncriptService Encription;

    @PostMapping("GetAddNewOrEditBankAccount")
    public ResponseEntity<?> GetAddNewOrder(HttpServletRequest request, HttpServletResponse response)
    {


        return ResponseEntity.status(HttpStatus.OK).body("Yes");
    }


}

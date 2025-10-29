package com.sorapp.jowncms.jowncms.Controllers.Admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/Wait")
@RestController
public class AdminWaitController
{

    @GetMapping("")
    public ResponseEntity<?> WaitResponse()
    {
        return ResponseEntity.ok("...");
    }

}

package com.example.capstone2.Controller;

import com.example.capstone2.Service.SendEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/email")
public class EmailController {
    @Autowired
    private SendEmailService sendEmailService;

    @GetMapping("/sendemail")
    public String sendEmail(){
        sendEmailService.sendEmail("leenamansour010@gmail.com","test body","test subject");
        return "sent successfully";

    }
}

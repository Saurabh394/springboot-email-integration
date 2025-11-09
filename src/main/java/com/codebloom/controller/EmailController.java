package com.codebloom.controller;

import com.codebloom.EmailRequest;
import com.codebloom.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/sendEmail")
    public String sendEmail(@RequestBody EmailRequest emailRequest){
        return emailService.sendSimpleEmail(emailRequest);
    }

    @PostMapping("/sendEmailWithAttachment")
    public String sendEmailWithAttachment(@RequestBody EmailRequest emailRequest){
        return emailService.sendEmailWithAttachment(emailRequest);
    }
}

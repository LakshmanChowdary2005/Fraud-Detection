package com.example.frauddetection.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailTestController {

    @Autowired
    private JavaMailSender mailSender;

    @GetMapping("/test-mail")
    public String testMail(){

        try{

            SimpleMailMessage message =
                    new SimpleMailMessage();

            // SEND TO YOUR EMAIL

            message.setTo(
                    "YOUR_GMAIL@gmail.com"
            );

            message.setSubject(
                    "Spring Boot Mail Test"
            );

            message.setText(
                    "Mail system working successfully."
            );

            mailSender.send(message);

            return "MAIL_SENT_SUCCESSFULLY";

        }catch(Exception e){

            e.printStackTrace();

            return e.getMessage();
        }
    }
}
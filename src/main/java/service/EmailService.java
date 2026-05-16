package com.example.frauddetection.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender sender;

    public void sendFraudAlert(
            String toEmail,
            String username,
            double amount,
            String location
    ) {

        try {

            SimpleMailMessage message =
                    new SimpleMailMessage();

            message.setTo(toEmail);

            message.setSubject(
                    "Fraud Alert Test"
            );

            message.setText(
                    "TEST MAIL SUCCESS"
            );

            sender.send(message);

            System.out.println(
                    "EMAIL SENT SUCCESSFULLY"
            );

        } catch (Exception e) {

            System.out.println(
                    "EMAIL FAILED"
            );

            e.printStackTrace();
        }
    }
}
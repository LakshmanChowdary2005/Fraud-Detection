package com.example.frauddetection.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.stereotype.Service;

import java.util.HashMap;

import java.util.Map;

import java.util.Random;

@Service
public class OtpService {

    @Autowired
    private JavaMailSender mailSender;

    // STORE OTP

    private Map<String, String> otpStorage =
            new HashMap<>();

    // SEND OTP

    public String sendOtp(String email){

        try{

            System.out.println(
                    "EMAIL RECEIVED : " + email
            );

            // GENERATE OTP

            String otp =

                    String.valueOf(

                            100000 +

                                    new Random().nextInt(900000)
                    );

            System.out.println(
                    "OTP GENERATED : " + otp
            );

            // STORE OTP

            otpStorage.put(email, otp);

            // CREATE MAIL

            SimpleMailMessage message =
                    new SimpleMailMessage();

            // SENDER

            message.setFrom(
                    "YOUR_GMAIL@gmail.com"
            );

            // RECEIVER

            message.setTo(email);

            // SUBJECT

            message.setSubject(
                    " Banking Fraud Detection OTP"
            );

            // MESSAGE

            message.setText(

                    "Your OTP is : "

                            + otp +

                            "\n\nDo not share this OTP."
            );

            System.out.println(
                    "SENDING MAIL..."
            );

            // SEND EMAIL

            mailSender.send(message);

            System.out.println(
                    "MAIL SENT SUCCESSFULLY"
            );

            return "OTP_SENT";

        }catch(Exception e){

            e.printStackTrace();

            return e.getMessage();
        }
    }

    // VERIFY OTP

    public String verifyOtp(

            String email,

            String otp

    ){

        String storedOtp =
                otpStorage.get(email);

        if(

                storedOtp != null

                        &&

                        storedOtp.equals(otp)

        ){

            return "OTP_VERIFIED";
        }

        return "INVALID_OTP";
    }
}
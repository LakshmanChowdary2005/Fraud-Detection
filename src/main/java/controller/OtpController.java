package com.example.frauddetection.controller;

import com.example.frauddetection.service.OtpService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/otp")
@CrossOrigin("*")
public class OtpController {

    @Autowired
    private OtpService otpService;

    // SEND OTP

    @PostMapping("/send")
    public String sendOtp(

            @RequestBody Map<String, String> request

    ){

        String email =
                request.get("email");

        return otpService.sendOtp(
                email
        );
    }

    // VERIFY OTP

    @PostMapping("/verify")
    public String verifyOtp(

            @RequestBody Map<String, String> request

    ){

        String email =
                request.get("email");

        String otp =
                request.get("otp");

        return otpService.verifyOtp(

                email,

                otp
        );
    }
}
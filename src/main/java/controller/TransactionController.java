package com.example.frauddetection.controller;

import com.example.frauddetection.model.Transaction;

import com.example.frauddetection.service.TransactionService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@CrossOrigin("*")
public class TransactionController {

    @Autowired
    private TransactionService service;

    // SAVE TRANSACTION

    @PostMapping
    public Transaction saveTransaction(

            @RequestBody Transaction transaction,

            HttpServletRequest request

    ){

        // IP ADDRESS

        transaction.setIpAddress(

                request.getRemoteAddr()
        );

        // GEO LOCATION

        transaction.setCity(
                "Hyderabad"
        );

        transaction.setCountry(
                "India"
        );

        // DEVICE TRACKING

        String userAgent =
                request.getHeader(
                        "User-Agent"
                );

        if(userAgent != null){

            if(userAgent.contains("Windows")){

                transaction.setOperatingSystem(
                        "Windows"
                );

            }else if(userAgent.contains("Mac")){

                transaction.setOperatingSystem(
                        "MacOS"
                );

            }else{

                transaction.setOperatingSystem(
                        "Unknown"
                );
            }

            if(userAgent.contains("Chrome")){

                transaction.setBrowser(
                        "Chrome"
                );

            }else if(userAgent.contains("Firefox")){

                transaction.setBrowser(
                        "Firefox"
                );

            }else{

                transaction.setBrowser(
                        "Unknown"
                );
            }

            if(userAgent.contains("Mobile")){

                transaction.setDeviceType(
                        "Mobile"
                );

            }else{

                transaction.setDeviceType(
                        "Desktop"
                );
            }
        }

        return service.saveTransaction(
                transaction
        );
    }

    // GET ALL

    @GetMapping
    public List<Transaction> getAllTransactions(){

        return service.getAllTransactions();
    }
}
package com.example.frauddetection.service;

import com.example.frauddetection.model.Transaction;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

@Service
public class FraudDetectionService {

    @Autowired
    private EmailService emailService;

    // Fraud Detection Logic
    public String checkFraud(Transaction t) {

        boolean fraud = false;

        // RULE 1: Large amount
        if (t.getAmount() > 150000) {
            fraud = true;
        }

        // RULE 2: Unknown location
        if (t.getLocation().equalsIgnoreCase("Unknown")) {
            fraud = true;
        }

        // RULE 3: Very small suspicious amount
        if (t.getAmount() < 5) {
            fraud = true;
        }

        // IF FRAUD DETECTED
        if (fraud) {

            // SEND EMAIL
            emailService.sendFraudAlert(

                    t.getSenderEmail(),

                    t.getSender(),

                    t.getAmount(),

                    t.getLocation()
            );

            return "FRAUD";
        }

        return "SAFE";
    }
}
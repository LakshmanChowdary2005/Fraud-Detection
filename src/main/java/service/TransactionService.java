package com.example.frauddetection.service;

import com.example.frauddetection.model.Transaction;

import com.example.frauddetection.repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.messaging.simp.SimpMessagingTemplate;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    // LIVE WEBSOCKET

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    // AUDIT LOGS

    @Autowired
    private AuditService auditService;

    // TIMELINE SERVICE

    @Autowired
    private TimelineService timelineService;

    // SAVE TRANSACTION

    public Transaction saveTransaction(

            Transaction transaction

    ){

        // TIMELINE EVENT

        timelineService.addEvent(

                transaction.getSender(),

                "Transaction Created"
        );

        // =========================
        // AI FRAUD SCORING
        // =========================

        int score = 0;

        // AMOUNT ANALYSIS

        if(

                transaction.getAmount() >= 100000

        ){

            score += 90;

        }else if(

                transaction.getAmount() >= 50000

        ){

            score += 60;

        }else{

            score += 20;
        }

        // DEVICE ANALYSIS

        if(

                "Mobile".equals(
                        transaction.getDeviceType()
                )

        ){

            score += 5;
        }

        // LOCATION ANALYSIS

        if(

                "Unknown".equals(
                        transaction.getLocation()
                )

        ){

            score += 10;
        }

        // SET FRAUD SCORE

        transaction.setFraudScore(
                score
        );

        // RISK LEVEL

        if(score >= 80){

            transaction.setRiskLevel(
                    "HIGH"
            );

        }else if(score >= 50){

            transaction.setRiskLevel(
                    "MEDIUM"
            );

        }else{

            transaction.setRiskLevel(
                    "LOW"
            );
        }

        // =========================
        // FRAUD DETECTION
        // =========================

        if(

                transaction.getAmount() >= 100000

        ){

            transaction.setStatus(
                    "FRAUD"
            );

            transaction.setAccountStatus(
                    "FROZEN"
            );

            // AUDIT LOG

            auditService.logAction(

                    transaction.getSender(),

                    "Fraud Transaction Detected & Account Frozen"
            );

            // TIMELINE EVENTS

            timelineService.addEvent(

                    transaction.getSender(),

                    "Fraud Check Completed"
            );

            timelineService.addEvent(

                    transaction.getSender(),

                    "Account Frozen"
            );

        }else{

            transaction.setStatus(
                    "SAFE"
            );

            transaction.setAccountStatus(
                    "ACTIVE"
            );

            // AUDIT LOG

            auditService.logAction(

                    transaction.getSender(),

                    "Safe Transaction Completed"
            );

            // TIMELINE EVENT

            timelineService.addEvent(

                    transaction.getSender(),

                    "Transaction Approved"
            );
        }

        // SAVE TRANSACTION

        Transaction savedTransaction =

                repository.save(
                        transaction
                );

        // LIVE DASHBOARD UPDATE

        messagingTemplate.convertAndSend(

                "/topic/transactions",

                savedTransaction
        );

        // LIVE ADMIN NOTIFICATIONS

        messagingTemplate.convertAndSend(

                "/topic/admin-notifications",

                savedTransaction
        );

        return savedTransaction;
    }

    // GET ALL TRANSACTIONS

    public List<Transaction> getAllTransactions(){

        return repository.findAll();
    }

    // GET FRAUD TRANSACTIONS

    public List<Transaction> getFraudTransactions(){

        return repository.findAll()

                .stream()

                .filter(t ->

                        "FRAUD".equals(
                                t.getStatus()
                        )
                )

                .toList();
    }
}
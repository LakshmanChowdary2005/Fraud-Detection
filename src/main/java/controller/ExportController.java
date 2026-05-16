package com.example.frauddetection.controller;

import com.example.frauddetection.model.Transaction;

import com.example.frauddetection.repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpHeaders;

import org.springframework.http.MediaType;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExportController {

    @Autowired
    private TransactionRepository repository;

    @GetMapping("/export")
    public ResponseEntity<String> exportCSV(){

        List<Transaction> transactions =
                repository.findAll();

        StringBuilder csv =
                new StringBuilder();

        csv.append(
                "ID,Sender,Receiver,Amount,Location,Status\n"
        );

        for(Transaction t : transactions){

            csv.append(t.getId()).append(",")

                    .append(t.getSender()).append(",")

                    .append(t.getReceiver()).append(",")

                    .append(t.getAmount()).append(",")

                    .append(t.getLocation()).append(",")

                    .append(t.getStatus()).append("\n");
        }

        return ResponseEntity.ok()

                .header(

                        HttpHeaders.CONTENT_DISPOSITION,

                        "attachment; filename=transactions.csv"
                )

                .contentType(
                        MediaType.TEXT_PLAIN
                )

                .body(csv.toString());
    }
}
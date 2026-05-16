package com.example.frauddetection.controller;

import com.example.frauddetection.model.Transaction;
import com.example.frauddetection.service.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private TransactionService service;

    // ADMIN DASHBOARD
    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        List<Transaction> all =
                service.getAllTransactions();

        int total = all.size();

        int fraud = 0;

        for (Transaction t : all) {

            if ("FRAUD".equalsIgnoreCase(
                    t.getStatus())) {

                fraud++;
            }
        }

        int safe = total - fraud;

        Map<String, Object> map =
                new HashMap<>();

        map.put("totalTransactions", total);
        map.put("fraudTransactions", fraud);
        map.put("safeTransactions", safe);

        return map;
    }

    // FRAUD ALERTS
    @GetMapping("/alerts")
    public List<Transaction> alerts() {

        return service.getFraudTransactions();
    }
}
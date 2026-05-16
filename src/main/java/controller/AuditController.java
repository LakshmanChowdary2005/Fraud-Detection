package com.example.frauddetection.controller;

import com.example.frauddetection.model.AuditLog;

import com.example.frauddetection.repository.AuditLogRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audit")
@CrossOrigin("*")
public class AuditController {

    @Autowired
    private AuditLogRepository repository;

    // GET ALL AUDIT LOGS

    @GetMapping
    public List<AuditLog> getLogs(){

        return repository.findAll();
    }
}
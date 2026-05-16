package com.example.frauddetection.service;

import com.example.frauddetection.model.AuditLog;

import com.example.frauddetection.repository.AuditLogRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepository repository;

    public void logAction(

            String username,

            String action

    ){

        AuditLog log =
                new AuditLog();

        log.setUsername(
                username
        );

        log.setAction(
                action
        );

        log.setTime(

                LocalDateTime.now()
                        .toString()
        );

        repository.save(log);
    }
}
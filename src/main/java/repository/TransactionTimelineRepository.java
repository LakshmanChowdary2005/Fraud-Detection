package com.example.frauddetection.repository;

import com.example.frauddetection.model.TransactionTimeline;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionTimelineRepository
        extends JpaRepository<TransactionTimeline,Long> {
}
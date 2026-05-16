package com.example.frauddetection.service;

import com.example.frauddetection.model.TransactionTimeline;

import com.example.frauddetection.repository.TransactionTimelineRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TimelineService {

    @Autowired
    private TransactionTimelineRepository repository;

    public void addEvent(

            String sender,

            String event

    ){

        TransactionTimeline timeline =
                new TransactionTimeline();

        timeline.setSender(
                sender
        );

        timeline.setEvent(
                event
        );

        timeline.setTime(

                LocalDateTime.now()
                        .toString()
        );

        repository.save(
                timeline
        );
    }
}
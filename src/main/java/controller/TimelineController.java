package com.example.frauddetection.controller;

import com.example.frauddetection.model.TransactionTimeline;

import com.example.frauddetection.repository.TransactionTimelineRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/timeline")
@CrossOrigin("*")
public class TimelineController {

    @Autowired
    private TransactionTimelineRepository repository;

    // GET ALL TIMELINE EVENTS

    @GetMapping
    public List<TransactionTimeline> getTimeline(){

        return repository.findAll();
    }
}
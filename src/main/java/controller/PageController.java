package com.example.frauddetection.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // LOGIN PAGE

    @GetMapping("/")
    public String loginPage(){

        return "login";
    }

    // DASHBOARD

    @GetMapping("/dashboard")
    public String dashboard(){

        return "dashboard";
    }

    // ADMIN PANEL

    @GetMapping("/admin")
    public String admin(){

        return "admin";
    }

    // USER PANEL

    @GetMapping("/user")
    public String user(){

        return "user";
    }
}
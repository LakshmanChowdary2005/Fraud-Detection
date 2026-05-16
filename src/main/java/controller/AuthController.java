package com.example.frauddetection.controller;

import com.example.frauddetection.model.User;

import com.example.frauddetection.repository.UserRepository;

import com.example.frauddetection.service.AuditService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository repository;

    // AUDIT LOG

    @Autowired
    private AuditService auditService;

    // LOGIN

    @PostMapping("/login")
    public String login(

            @RequestBody User user

    ){

        User dbUser =

                repository.findByUsername(
                        user.getUsername()
                );

        if(

                dbUser != null &&

                        dbUser.getPassword().equals(
                                user.getPassword()
                        )

        ){

            // LOG LOGIN

            auditService.logAction(

                    dbUser.getUsername(),

                    "Logged Into System"
            );

            return dbUser.getRole();
        }

        return "INVALID";
    }

    // REGISTER

    @PostMapping("/register")
    public String register(

            @RequestBody User user

    ){

        if(

                repository.findByUsername(
                        user.getUsername()
                ) != null

        ){

            return "USER_ALREADY_EXISTS";
        }

        // DEFAULT ROLE

        if(

                user.getRole() == null ||

                        user.getRole().isEmpty()

        ){

            user.setRole(
                    "USER"
            );
        }

        repository.save(user);

        // LOG REGISTRATION

        auditService.logAction(

                user.getUsername(),

                "New User Registered"
        );

        return "REGISTER_SUCCESS";
    }
}
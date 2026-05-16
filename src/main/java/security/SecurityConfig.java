package com.example.frauddetection.config;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(

            HttpSecurity http

    ) throws Exception {

        http

                // DISABLE CSRF

                .csrf(csrf -> csrf.disable())

                // ALLOW ALL REQUESTS

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(

                                "/",

                                "/login",

                                "/dashboard",

                                "/admin",

                                "/otp/**",

                                "/transactions/**",

                                "/pdf/**",

                                "/qr/**",

                                "/test-mail",

                                "/ws/**",

                                "/css/**",

                                "/js/**"

                        ).permitAll()

                        .anyRequest().permitAll()
                )

                // DISABLE LOGIN FORM

                .formLogin(form -> form.disable());

        return http.build();
    }
}
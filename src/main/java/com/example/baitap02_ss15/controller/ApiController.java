package com.example.baitap02_ss15.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/api/auth/register")
    public String register() {
        return "Register API";
    }

    @GetMapping("/api/auth/login")
    public String login() {
        return "Login API";
    }

    @GetMapping("/api/customers")
    public String customers() {
        return "Customer API";
    }

    @GetMapping("/api/services")
    public String services() {
        return "Service API";
    }
}
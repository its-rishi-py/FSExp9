package com.AML3A.JWT.Auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.AML3A.JWT.Auth.Service.AuthService;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    AuthService service;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        System.out.println("Login API Hit");
        return service.login(username, password);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello! JWT Authentication Successful";
    }
}
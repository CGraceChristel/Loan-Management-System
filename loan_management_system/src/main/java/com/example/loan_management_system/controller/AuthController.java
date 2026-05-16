package com.example.loan_management_system.controller;


import com.example.loan_management_system.dto.LoginRequest;
import com.example.loan_management_system.dto.SignupRequest;
import com.example.loan_management_system.entity.User;
import com.example.loan_management_system.repository.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    
    public AuthController(UserService userService) { 
        this.userService = userService; 
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        User user = new User();
        user.setFullName(req.getFullName());
        user.setEmail(req.getEmail());
        user.setPassword(req.getPassword());
        user.setMobile(req.getMobile());
        user.setAadhaar(req.getAadhaar());
        user.setPan(req.getPan());
        user.setBankAccount(req.getBankAccount());
        user.setBankIfsc(req.getBankIfsc());
        if (req.getCreditScore() != null) {
            user.setCreditScore(req.getCreditScore());
        }
        
        User savedUser = userService.signup(user);
        return ResponseEntity.ok(Map.of("message", "User created", "userId", savedUser.getId()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        User user = userService.login(req.getIdentifier(), req.getPassword());
        if (user == null) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
        }
        return ResponseEntity.ok(Map.of("token", "dummy-token", "userId", user.getId(), "user", user));
    }
}


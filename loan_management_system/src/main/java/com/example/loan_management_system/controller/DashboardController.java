package com.example.loan_management_system.controller;

import java.security.Principal;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DashboardController {

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard(Principal principal) {
        // return user-specific dashboard data
        Map<String, Object> body = Map.of("user", principal != null ? principal.getName() : "anonymous", "loans", List.of());
        return ResponseEntity.ok(body);
    }
}


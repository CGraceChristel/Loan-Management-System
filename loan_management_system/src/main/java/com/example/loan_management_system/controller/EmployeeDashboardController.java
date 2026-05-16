package com.example.loan_management_system.controller;
import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/employee")
public class EmployeeDashboardController {
    @GetMapping("/dashboard")
    public ResponseEntity<?> getEmployeeDashboard(Principal principal) {
        Map<String, Object> body = Map.of(
                "employee", principal != null ? principal.getName() : "anonymous",
                "designation", "Loan Approval Officer",
                "emiOverview", Map.of(
                        "pending", 0,
                        "paid", 0
                ),

                "loanRequests", List.of() 
        );
        return ResponseEntity.ok(body);
    }
}


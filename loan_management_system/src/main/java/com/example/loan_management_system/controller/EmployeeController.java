package com.example.loan_management_system.controller;

import com.example.loan_management_system.entity.Employee;
import com.example.loan_management_system.repository.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/Employee")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/employee_login")
    public ResponseEntity<?> employeeLogin(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String mobile = request.get("mobile");
        String password = request.get("password");

        String identifier = email != null ? email : mobile;
        if (identifier == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email or mobile and password are required"));
        }

        Employee employee = employeeService.login(identifier, password);
        if (employee == null) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
        }

        return ResponseEntity.ok(Map.of(
            "id", employee.getId(),
            "userId", employee.getId(),
            "name", employee.getName() != null ? employee.getName() : "",
            "email", employee.getEmail() != null ? employee.getEmail() : "",
            "designation", employee.getDesignation() != null ? employee.getDesignation() : "",
            "branch", employee.getBranch() != null ? employee.getBranch() : ""
        ));
    }
}


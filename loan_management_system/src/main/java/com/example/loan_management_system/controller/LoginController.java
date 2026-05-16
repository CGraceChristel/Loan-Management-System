package com.example.loan_management_system.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.loan_management_system.entity.Employee;
import com.example.loan_management_system.repository.service.EmployeeService;
@Controller
public class LoginController {
    @Autowired
    private EmployeeService service;
    @GetMapping("/employee/login")
    public String loginPage() {
        return "employee_login";
    }
    @PostMapping("/employee/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session) {

        Employee e = service.login(email, password);
        if (e != null) {
            session.setAttribute("employee", e);
            return "redirect:/employee/dashboard";
        }
        return "employee_login";
    }
}


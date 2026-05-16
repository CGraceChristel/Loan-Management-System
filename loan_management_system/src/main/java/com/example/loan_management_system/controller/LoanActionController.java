package com.example.loan_management_system.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.loan_management_system.repository.service.LoanService;
@Controller
public class LoanActionController {
    @Autowired
    private LoanService service;
    @PostMapping("/loan/approve/{id}")
    public String approve(@PathVariable Long id) {
        service.updateStatus(id, "Approved");
        return "redirect:/employee/dashboard";
    }
    @PostMapping("/loan/reject/{id}")
    public String reject(@PathVariable Long id) {
        service.updateStatus(id, "Rejected");
        return "redirect:/employee/dashboard";
    }
}


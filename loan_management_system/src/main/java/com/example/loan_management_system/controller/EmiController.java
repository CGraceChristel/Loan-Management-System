package com.example.loan_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.loan_management_system.entity.Emi;
import com.example.loan_management_system.repository.EmiRepository;

@RestController
@RequestMapping("/api/emi")
public class EmiController {

    @Autowired
    private EmiRepository emiRepo;

    @GetMapping("/pending/{uid}")
    public List<Emi> getPending(@PathVariable Long uid) {
        return emiRepo.findPendingEmisByUser(uid);
    }
}


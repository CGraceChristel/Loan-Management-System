package com.example.loan_management_system.repository.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.loan_management_system.entity.LoanApplication;
import com.example.loan_management_system.repository.LoanApplicationRepository;

import java.util.List;
@Service
public class LoanService {
    @Autowired
    private LoanApplicationRepository repo;
    public List<LoanApplication> getPending() {
        return repo.findByStatus("Pending");
    }
    public void updateStatus(Long id, String status) {
        LoanApplication loan = repo.findById(id).orElse(null);
        if (loan != null) {
            loan.setStatus(status);
            repo.save(loan);
        }
    }
}

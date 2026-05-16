package com.example.loan_management_system.repository.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.loan_management_system.repository.EmiRecordRepository;
@Service
public class EmiService {
    @Autowired
    private EmiRecordRepository repo;
    public long countPaid() {
        return repo.countByStatus("Paid");
    }
    public long countPending() {
        return repo.countByStatus("Pending");
    }
}

package com.example.loan_management_system.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.loan_management_system.entity.LoanApplication;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
	List<LoanApplication> findByUserIdOrderByAppliedOnDesc(Long userId);
	List<LoanApplication> findByStatus(String status);
}


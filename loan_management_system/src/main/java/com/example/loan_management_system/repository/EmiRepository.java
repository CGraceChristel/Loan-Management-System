package com.example.loan_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.loan_management_system.entity.Emi;
import com.example.loan_management_system.entity.LoanApplication;

public interface EmiRepository extends JpaRepository<Emi, Long> {

    @Query("SELECT e FROM Emi e WHERE e.loanId IN (SELECT la.id FROM LoanApplication la WHERE la.userId = :uid) AND e.status = 'PENDING'")
    List<Emi> findPendingEmisByUser(Long uid);
}

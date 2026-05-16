package com.example.loan_management_system.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.loan_management_system.entity.LoanPlan;
public interface LoanPlanRepository extends JpaRepository<LoanPlan, Long> {
}


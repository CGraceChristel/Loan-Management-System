package com.example.loan_management_system.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.loan_management_system.entity.EmiRecord;
public interface EmiRecordRepository extends JpaRepository<EmiRecord, Long> {
    long countByStatus(String status);
}


package com.example.loan_management_system.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.loan_management_system.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Employee findByEmail(String email);
}


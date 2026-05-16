package com.example.loan_management_system.repository.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.loan_management_system.entity.Employee;
import com.example.loan_management_system.repository.EmployeeRepository;
@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;
    public Employee login(String identifier, String password) {
        Employee e = repo.findByEmail(identifier);
        if (e != null && e.getPassword() != null && e.getPassword().equals(password)) {
            return e;
        }
        return null;
    }
}


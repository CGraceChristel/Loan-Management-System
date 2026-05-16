package com.example.loan_management_system.repository.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.loan_management_system.entity.User;
import com.example.loan_management_system.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User signup(User user){
        return repo.save(user);
    }

    public User login(String identifier, String password){
        // Try email first
        User u = repo.findByEmail(identifier);
        if(u == null) {
            // Try mobile if email not found
            u = repo.findByMobile(identifier);
        }
        if(u == null) return null;

        if(!u.getPassword().equals(password)) return null;

        return u;
    }

    public User getDashboardData(Long userId){
        return repo.findById(userId).orElse(null);
    }
}


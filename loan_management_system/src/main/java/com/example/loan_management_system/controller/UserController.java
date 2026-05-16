package com.example.loan_management_system.controller;

import com.example.loan_management_system.entity.User;
import com.example.loan_management_system.repository.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService service;

    // SIGNUP
    @PostMapping("/signup")
    public User signup(@RequestBody Map<String, Object> request){
        User user = new User();
        if (request.get("fullName") != null) user.setFullName((String) request.get("fullName"));
        if (request.get("email") != null) user.setEmail((String) request.get("email"));
        if (request.get("password") != null) user.setPassword((String) request.get("password"));
        if (request.get("mobile") != null) user.setMobile((String) request.get("mobile"));
        if (request.get("dob") != null) user.setDob((String) request.get("dob"));
        if (request.get("age") != null) user.setAge(((Number) request.get("age")).intValue());
        if (request.get("gender") != null) user.setGender((String) request.get("gender"));
        if (request.get("residentialAddress") != null) user.setResidentialAddress((String) request.get("residentialAddress"));
        if (request.get("aadhaar") != null) user.setAadhaar((String) request.get("aadhaar"));
        if (request.get("pan") != null) user.setPan((String) request.get("pan"));
        if (request.get("bankAccount") != null) user.setBankAccount((String) request.get("bankAccount"));
        if (request.get("bankIfsc") != null) user.setBankIfsc((String) request.get("bankIfsc"));
        return service.signup(user);
    }

    // LOGIN
    @PostMapping("/login")
    public User login(@RequestBody Map<String, String> request){
        String email = request.get("email");
        String mobile = request.get("mobile");
        String password = request.get("password");
        
        String identifier = email != null ? email : mobile;
        if (identifier == null || password == null) {
            return null;
        }
        
        return service.login(identifier, password);
    }

    // DASHBOARD
    @GetMapping("/dashboard/{userId}")
    public User getDashboard(@PathVariable Long userId){
        return service.getDashboardData(userId);
    }
}


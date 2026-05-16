package com.example.loan_management_system.controller;

import com.example.loan_management_system.entity.Employee;
import com.example.loan_management_system.entity.LoanApplication;
import com.example.loan_management_system.entity.User;
import com.example.loan_management_system.repository.LoanApplicationRepository;
import com.example.loan_management_system.repository.UserRepository;
import com.example.loan_management_system.repository.service.EmiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class EmployeeDashboardPageController {

    @Autowired
    private LoanApplicationRepository loanAppRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private EmiService emiService;

    @GetMapping("/employee/dashboard")
    public String employeeDashboard(HttpSession session, Model model) {
        Employee emp = (Employee) session.getAttribute("employee");
        if (emp == null) {
            return "redirect:/employee/login";
        }

        model.addAttribute("emp", emp);

        // Get all loan applications
        List<LoanApplication> allApplications = loanAppRepo.findAll();
        
        // Create DTOs with user information
        List<Map<String, Object>> loanRequests = new ArrayList<>();
        for (LoanApplication app : allApplications) {
            User user = userRepo.findById(app.getUserId()).orElse(null);
            Map<String, Object> dto = Map.of(
                "id", app.getId(),
                "userName", user != null ? user.getFullName() : "Unknown",
                "loanType", "Loan Plan " + app.getPlanId(),
                "loanAmount", app.getAmount() != null ? app.getAmount() : 0,
                "tenureMonths", app.getTenureMonths() != null ? app.getTenureMonths() : 0,
                "creditScore", user != null ? user.getCreditScore() : 0,
                "income", user != null && user.getAnnualCtc() != null ? user.getAnnualCtc() : 0,
                "status", app.getStatus() != null ? app.getStatus() : "PENDING",
                "appliedOn", app.getAppliedOn() != null ? app.getAppliedOn() : java.time.Instant.now()
            );
            loanRequests.add(dto);
        }

        model.addAttribute("loanRequests", loanRequests);
        model.addAttribute("pending", emiService.countPending());
        model.addAttribute("paid", emiService.countPaid());

        return "employee_dashboard";
    }
}


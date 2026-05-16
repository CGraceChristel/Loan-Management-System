package com.example.loan_management_system.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.loan_management_system.entity.LoanApplication;
import com.example.loan_management_system.entity.LoanPlan;
import com.example.loan_management_system.repository.LoanApplicationRepository;
import com.example.loan_management_system.repository.LoanPlanRepository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/loan")
@CrossOrigin(origins = "*")
public class LoanController {

  private final LoanPlanRepository planRepo;
  private final LoanApplicationRepository appRepo;

  public LoanController(LoanPlanRepository planRepo, LoanApplicationRepository appRepo) {
    this.planRepo = planRepo;
    this.appRepo = appRepo;
  }
  @GetMapping("/plans")
  public List<LoanPlan> getPlans() {
    return planRepo.findAll();
  }
  @PostMapping("/apply")
  public ResponseEntity<?> apply(@RequestBody ApplyRequest req) {
    if (req.getUserId() == null || req.getPlanId() == null || req.getAmount() == null) {
      return ResponseEntity.badRequest().body(java.util.Map.of("message","Missing required fields"));
    }

    LoanPlan plan = planRepo.findById(req.getPlanId()).orElse(null);
    if (plan == null) return ResponseEntity.badRequest().body(java.util.Map.of("message","Loan plan not found"));

    LoanApplication app = new LoanApplication();
    app.setApplicationNumber("AP-" + UUID.randomUUID().toString().substring(0,8).toUpperCase());
    app.setUserId(req.getUserId());
    app.setPlanId(req.getPlanId());
    app.setAmount(req.getAmount());
    app.setTenureMonths(req.getTenureMonths());
    app.setStatus("PENDING");
    app.setAppliedOn(Instant.now());
    appRepo.save(app);
    return ResponseEntity.status(201).body(java.util.Map.of("message","Application submitted","applicationId",app.getApplicationNumber()));
  }
  public static class ApplyRequest {
    private Long userId;
    private Long planId;
    private Long amount;
    private Integer tenureMonths;
    public Long getUserId(){return userId;} public void setUserId(Long u){this.userId=u;}
    public Long getPlanId(){return planId;} public void setPlanId(Long p){this.planId=p;}
    public Long getAmount(){return amount;} public void setAmount(Long a){this.amount=a;}
    public Integer getTenureMonths(){return tenureMonths;} public void setTenureMonths(Integer t){this.tenureMonths=t;}
  }
}


package com.example.loan_management_system.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name = "loan_applications")
public class LoanApplication {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name="application_number", unique=true)
  private String applicationNumber;

  @Column(name="user_id", nullable=false)
  private Long userId;

  @Column(name="plan_id")
  private Long planId;

  private Long amount;
  private Integer tenureMonths;
  private String status = "PENDING";

  @Column(name="applied_on")
  private Instant appliedOn = Instant.now();

  private String reviewedBy;
  private Instant reviewedOn;
  private String remarks;

  // getters / setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getApplicationNumber() { return applicationNumber; }
  public void setApplicationNumber(String applicationNumber) { this.applicationNumber = applicationNumber; }

  public Long getUserId() { return userId; }
  public void setUserId(Long userId) { this.userId = userId; }

  public Long getPlanId() { return planId; }
  public void setPlanId(Long planId) { this.planId = planId; }

  public Long getAmount() { return amount; }
  public void setAmount(Long amount) { this.amount = amount; }

  public Integer getTenureMonths() { return tenureMonths; }
  public void setTenureMonths(Integer tenureMonths) { this.tenureMonths = tenureMonths; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }

  public Instant getAppliedOn() { return appliedOn; }
  public void setAppliedOn(Instant appliedOn) { this.appliedOn = appliedOn; }

  public String getReviewedBy() { return reviewedBy; }
  public void setReviewedBy(String reviewedBy) { this.reviewedBy = reviewedBy; }

  public Instant getReviewedOn() { return reviewedOn; }
  public void setReviewedOn(Instant reviewedOn) { this.reviewedOn = reviewedOn; }

  public String getRemarks() { return remarks; }
  public void setRemarks(String remarks) { this.remarks = remarks; }
}

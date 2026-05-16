package com.example.loan_management_system.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "loan_plans")
public class LoanPlan {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true)
  private String code;

  private String name;

  @Column(name="interest_rate")
  private BigDecimal interestRate;

  @Column(name="max_amount")
  private Long maxAmount;

  @Column(name="min_tenure_months")
  private Integer minTenureMonths;

  @Column(name="created_at")
  private Instant createdAt = Instant.now();

  // getters / setters
  // ... (generate via IDE or Lombok)
}


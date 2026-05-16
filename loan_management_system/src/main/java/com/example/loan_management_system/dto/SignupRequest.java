package com.example.loan_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupRequest {
  @NotBlank private String fullName;

  @Email private String email;

  // either mobile or email must be provided - simple approach: allow both optional but frontend sends both
  private String mobile;

  @NotBlank @Size(min = 6, message = "Password must be at least 6 characters")
  private String password;

  private String aadhaar;
  private String pan;
  private String bankAccount;
  private String bankIfsc;
  private Integer creditScore;

  // getters / setters
  public String getFullName() { return fullName; }
  public void setFullName(String fullName) { this.fullName = fullName; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getMobile() { return mobile; }
  public void setMobile(String mobile) { this.mobile = mobile; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public String getAadhaar() { return aadhaar; }
  public void setAadhaar(String aadhaar) { this.aadhaar = aadhaar; }
  public String getPan() { return pan; }
  public void setPan(String pan) { this.pan = pan; }
  public String getBankAccount() { return bankAccount; }
  public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }
  public String getBankIfsc() { return bankIfsc; }
  public void setBankIfsc(String bankIfsc) { this.bankIfsc = bankIfsc; }
  public Integer getCreditScore() { return creditScore; }
  public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }
}


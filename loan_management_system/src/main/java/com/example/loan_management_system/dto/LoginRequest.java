package com.example.loan_management_system.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
  @NotBlank private String identifier; // email or mobile
  @NotBlank private String password;

  public String getIdentifier() { return identifier; }
  public void setIdentifier(String identifier) { this.identifier = identifier; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
}


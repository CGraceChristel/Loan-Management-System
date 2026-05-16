package com.example.loan_management_system.dto;

public class AuthResponse {
	  private String token;
	  private Long expiresIn;
	  private Long userId;
	  private String fullName;
	  private String email;

	  public AuthResponse() {}

	  public AuthResponse(String token, Long expiresIn, Long userId, String fullName, String email) {
	    this.token = token; this.expiresIn = expiresIn; this.userId = userId; this.fullName = fullName; this.email = email;
	  }

	  // getters/setters
	  public String getToken() { return token; }
	  public void setToken(String token) { this.token = token; }
	  public Long getExpiresIn() { return expiresIn; }
	  public void setExpiresIn(Long expiresIn) { this.expiresIn = expiresIn; }
	  public Long getUserId() { return userId; }
	  public void setUserId(Long userId) { this.userId = userId; }
	  public String getFullName() { return fullName; }
	  public void setFullName(String fullName) { this.fullName = fullName; }
	  public String getEmail() { return email; }
	  public void setEmail(String email) { this.email = email; }
	}



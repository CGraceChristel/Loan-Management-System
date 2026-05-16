package com.example.loan_management_system.entity;
import jakarta.persistence.*;

@Entity
public class EmiRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long loanId;
    private String status; // Paid or Pending

    // getters & setters
}


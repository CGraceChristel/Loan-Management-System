package com.example.loan_management_system.entity;
import java.sql.Date;
import java.sql.Timestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "emi")
public class Emi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "emi_number", unique = true, nullable = false)
    private String emiNumber;
    @Column(name = "loan_id", nullable = false)
    private Long loanId;
    private Date dueDate;
    private Long amount;

    private String status;  
    private Timestamp paidOn;
    private String paymentReference;

    private Timestamp createdAt;

    // getters & setters
}


package com.example.myfirstapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// 1. @Entity tells Spring: "Create a database table for this class!"
@Entity
public class Ticket {

    // 2. @Id tells Spring: "This is the Primary Key"
    @Id
    // 3. @GeneratedValue tells Spring: "Auto-increment this ID (1, 2, 3...)"
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String issueDescription;
    private String status; // e.g., "OPEN", "CLOSED", "ESCALATED"

    // --- Empty Constructor (Required by Spring Boot to do its magic) ---
    public Ticket() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    // --- We need Getters and Setters here! ---
}
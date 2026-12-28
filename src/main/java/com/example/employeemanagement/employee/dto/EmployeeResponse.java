package com.example.employeemanagement.employee.dto;

import java.time.Instant;
import java.util.UUID;

public class EmployeeResponse {
    private UUID id;
    private String name;
    private String email;
    private String address;
    private Instant createdAt;
    private Instant updatedAt;

    public EmployeeResponse(
            UUID id,
            String name,
            String email,
            String address,
            Instant createdAt,
            Instant updatedAt) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
package com.jobportal.backend.dto;

public class ApplicantResponse {
    private Long userId;
    private String name;
    private String email;
    private String status;

    public ApplicantResponse(
            Long userId,
            String name,
            String email,
            String status) {
        this.userId=userId;
        this.name = name;
        this.email = email;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getStatus() {
        return status;
    }

    public Long getUserId() {
        return userId;
    }
}
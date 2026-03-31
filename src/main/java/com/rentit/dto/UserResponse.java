package com.rentit.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserResponse {
    private UUID id;
    private String email;
    private String fullName;
    private String phone;
    private String userType;
    private Boolean isActive;
    private Boolean isVerified;
    private LocalDateTime createdAt;

    private UserResponse(Builder builder) {
        this.id = builder.id;
        this.email = builder.email;
        this.fullName = builder.fullName;
        this.phone = builder.phone;
        this.userType = builder.userType;
        this.isActive = builder.isActive;
        this.isVerified = builder.isVerified;
        this.createdAt = builder.createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private String email;
        private String fullName;
        private String phone;
        private String userType;
        private Boolean isActive;
        private Boolean isVerified;
        private LocalDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder userType(String userType) { this.userType = userType; return this; }
        public Builder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public Builder isVerified(Boolean isVerified) { this.isVerified = isVerified; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public UserResponse build() {
            return new UserResponse(this);
        }
    }

    // Getters
    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getUserType() { return userType; }
    public Boolean getIsActive() { return isActive; }
    public Boolean getIsVerified() { return isVerified; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
package com.rentit.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class ListingResponse {
    private UUID id;
    private UserResponse owner;
    private String title;
    private String description;
    private String category;
    private String type;
    private BigDecimal pricePerDay;
    private BigDecimal securityDeposit;
    private String location;
    private String city;
    private String state;
    private Object specifications;
    private String[] images;
    private Boolean isAvailable;
    private Boolean isPublished;
    private BigDecimal totalRatings;
    private Integer ratingCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private ListingResponse(Builder builder) {
        this.id = builder.id;
        this.owner = builder.owner;
        this.title = builder.title;
        this.description = builder.description;
        this.category = builder.category;
        this.type = builder.type;
        this.pricePerDay = builder.pricePerDay;
        this.securityDeposit = builder.securityDeposit;
        this.location = builder.location;
        this.city = builder.city;
        this.state = builder.state;
        this.specifications = builder.specifications;
        this.images = builder.images;
        this.isAvailable = builder.isAvailable;
        this.isPublished = builder.isPublished;
        this.totalRatings = builder.totalRatings;
        this.ratingCount = builder.ratingCount;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UserResponse owner;
        private String title;
        private String description;
        private String category;
        private String type;
        private BigDecimal pricePerDay;
        private BigDecimal securityDeposit;
        private String location;
        private String city;
        private String state;
        private Object specifications;
        private String[] images;
        private Boolean isAvailable;
        private Boolean isPublished;
        private BigDecimal totalRatings;
        private Integer ratingCount;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder owner(UserResponse owner) { this.owner = owner; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder pricePerDay(BigDecimal pricePerDay) { this.pricePerDay = pricePerDay; return this; }
        public Builder securityDeposit(BigDecimal securityDeposit) { this.securityDeposit = securityDeposit; return this; }
        public Builder location(String location) { this.location = location; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public Builder state(String state) { this.state = state; return this; }
        public Builder specifications(Object specifications) { this.specifications = specifications; return this; }
        public Builder images(String[] images) { this.images = images; return this; }
        public Builder isAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; return this; }
        public Builder isPublished(Boolean isPublished) { this.isPublished = isPublished; return this; }
        public Builder totalRatings(BigDecimal totalRatings) { this.totalRatings = totalRatings; return this; }
        public Builder ratingCount(Integer ratingCount) { this.ratingCount = ratingCount; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public ListingResponse build() {
            return new ListingResponse(this);
        }
    }

    // Getters
    public UUID getId() { return id; }
    public UserResponse getOwner() { return owner; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getType() { return type; }
    public BigDecimal getPricePerDay() { return pricePerDay; }
    public BigDecimal getSecurityDeposit() { return securityDeposit; }
    public String getLocation() { return location; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public Object getSpecifications() { return specifications; }
    public String[] getImages() { return images; }
    public Boolean getIsAvailable() { return isAvailable; }
    public Boolean getIsPublished() { return isPublished; }
    public BigDecimal getTotalRatings() { return totalRatings; }
    public Integer getRatingCount() { return ratingCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
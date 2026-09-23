package com.example.servicemanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ServiceItemRequest {

    @NotBlank(message = "Category name is required")
    private String categoryName;

    private String partsUpdated;

    @NotNull(message = "Item cost is required")
    @Min(value = 0, message = "Item cost must be positive or zero")
    private Double cost;

    public ServiceItemRequest() {
    }

    public ServiceItemRequest(String categoryName, String partsUpdated, Double cost) {
        this.categoryName = categoryName;
        this.partsUpdated = partsUpdated;
        this.cost = cost;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getPartsUpdated() {
        return partsUpdated;
    }

    public void setPartsUpdated(String partsUpdated) {
        this.partsUpdated = partsUpdated;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }
}

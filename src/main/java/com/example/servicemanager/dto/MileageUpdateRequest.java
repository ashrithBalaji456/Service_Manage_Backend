package com.example.servicemanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class MileageUpdateRequest {

    @NotNull(message = "Current mileage is required")
    @Min(value = 0, message = "Mileage must be positive or zero")
    private Integer currentMileage;

    public MileageUpdateRequest() {
    }

    public Integer getCurrentMileage() {
        return currentMileage;
    }

    public void setCurrentMileage(Integer currentMileage) {
        this.currentMileage = currentMileage;
    }
}

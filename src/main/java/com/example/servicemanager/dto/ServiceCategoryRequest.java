package com.example.servicemanager.dto;

import com.example.servicemanager.enums.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ServiceCategoryRequest {

    @NotBlank(message = "Category name is required")
    private String name;

    @NotNull(message = "Vehicle type is required (CAR, BIKE, or ALL)")
    private VehicleType vehicleType;

    private String description;

    public ServiceCategoryRequest() {
    }

    public ServiceCategoryRequest(String name, VehicleType vehicleType, String description) {
        this.name = name;
        this.vehicleType = vehicleType;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

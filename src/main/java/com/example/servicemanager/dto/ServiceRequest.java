package com.example.servicemanager.dto;

import com.example.servicemanager.enums.ServiceType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ServiceRequest {

    @NotNull(message = "Service date is required")
    private LocalDate serviceDate;

    @NotNull(message = "Next service date is required")
    private LocalDate nextServiceDate;

    @NotNull(message = "Mileage at service is required")
    @Min(value = 0, message = "Mileage at service must be positive or zero")
    private Integer mileageAtService;

    @NotNull(message = "Next service mileage is required")
    @Min(value = 0, message = "Next service mileage must be positive or zero")
    private Integer nextServiceMileage;

    @NotNull(message = "Service cost is required")
    @Min(value = 0, message = "Service cost must be positive or zero")
    private Double serviceCost;

    @NotNull(message = "Service type is required")
    private ServiceType serviceType;

    private String remarks;

    public ServiceRequest() {
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public LocalDate getNextServiceDate() {
        return nextServiceDate;
    }

    public void setNextServiceDate(LocalDate nextServiceDate) {
        this.nextServiceDate = nextServiceDate;
    }

    public Integer getMileageAtService() {
        return mileageAtService;
    }

    public void setMileageAtService(Integer mileageAtService) {
        this.mileageAtService = mileageAtService;
    }

    public Integer getNextServiceMileage() {
        return nextServiceMileage;
    }

    public void setNextServiceMileage(Integer nextServiceMileage) {
        this.nextServiceMileage = nextServiceMileage;
    }

    public Double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(Double serviceCost) {
        this.serviceCost = serviceCost;
    }

    public ServiceType getServiceType() {
        return serviceType;
    }

    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}

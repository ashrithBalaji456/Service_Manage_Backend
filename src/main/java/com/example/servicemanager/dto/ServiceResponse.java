package com.example.servicemanager.dto;

import com.example.servicemanager.enums.ServiceType;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ServiceResponse {

    private Long id;
    private Long vehicleId;
    private LocalDate serviceDate;
    private LocalDate nextServiceDate;
    private Integer mileageAtService;
    private Integer nextServiceMileage;
    private Double serviceCost;
    private ServiceType serviceType;
    private String remarks;
    private List<ServiceItemResponse> items = new ArrayList<>();

    public ServiceResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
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

    public List<ServiceItemResponse> getItems() {
        return items;
    }

    public void setItems(List<ServiceItemResponse> items) {
        this.items = items;
    }
}

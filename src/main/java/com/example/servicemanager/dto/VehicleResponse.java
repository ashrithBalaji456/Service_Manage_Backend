package com.example.servicemanager.dto;

import com.example.servicemanager.enums.FuelType;
import com.example.servicemanager.enums.VehicleType;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class VehicleResponse {

    private Long id;
    private String vehicleNumber;
    private String ownerName;
    private String ownerPhone;
    private String ownerEmail;
    private String brand;
    private String model;
    private FuelType fuelType;
    private VehicleType vehicleType;
    private Integer currentMileage;
    private String garageName;
    private LocalDate purchaseDate;
    private LocalDateTime createdAt;
    private LocalDate lastServiceDate;
    private LocalDate nextServiceDate;
    private Integer nextServiceMileage;
    private String serviceStatus; // OVERDUE, DUE_THIS_WEEK, DUE_BY_MILEAGE, OK
    private Boolean serviceInformed;
    private Double firstServiceCost;

    public VehicleResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerPhone() {
        return ownerPhone;
    }

    public void setOwnerPhone(String ownerPhone) {
        this.ownerPhone = ownerPhone;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public Integer getCurrentMileage() {
        return currentMileage;
    }

    public void setCurrentMileage(Integer currentMileage) {
        this.currentMileage = currentMileage;
    }

    public String getGarageName() {
        return garageName;
    }

    public void setGarageName(String garageName) {
        this.garageName = garageName;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getLastServiceDate() {
        return lastServiceDate;
    }

    public void setLastServiceDate(LocalDate lastServiceDate) {
        this.lastServiceDate = lastServiceDate;
    }

    public LocalDate getNextServiceDate() {
        return nextServiceDate;
    }

    public void setNextServiceDate(LocalDate nextServiceDate) {
        this.nextServiceDate = nextServiceDate;
    }

    public Integer getNextServiceMileage() {
        return nextServiceMileage;
    }

    public void setNextServiceMileage(Integer nextServiceMileage) {
        this.nextServiceMileage = nextServiceMileage;
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    public void setServiceStatus(String serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    public Boolean getServiceInformed() {
        return serviceInformed;
    }

    public void setServiceInformed(Boolean serviceInformed) {
        this.serviceInformed = serviceInformed;
    }

    public Double getFirstServiceCost() {
        return firstServiceCost;
    }

    public void setFirstServiceCost(Double firstServiceCost) {
        this.firstServiceCost = firstServiceCost;
    }
}

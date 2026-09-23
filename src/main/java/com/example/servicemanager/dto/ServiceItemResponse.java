package com.example.servicemanager.dto;

public class ServiceItemResponse {

    private Long id;
    private String categoryName;
    private String partsUpdated;
    private Double cost;

    public ServiceItemResponse() {
    }

    public ServiceItemResponse(Long id, String categoryName, String partsUpdated, Double cost) {
        this.id = id;
        this.categoryName = categoryName;
        this.partsUpdated = partsUpdated;
        this.cost = cost;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

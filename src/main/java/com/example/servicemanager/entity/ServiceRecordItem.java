package com.example.servicemanager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "service_record_items")
public class ServiceRecordItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_record_id", nullable = false)
    private ServiceRecord serviceRecord;

    @Column(name = "category_name", nullable = false)
    private String categoryName;

    @Column(name = "parts_updated", length = 500)
    private String partsUpdated;

    @Column(nullable = false)
    private Double cost;

    public ServiceRecordItem() {
    }

    public ServiceRecordItem(String categoryName, String partsUpdated, Double cost) {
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

    public ServiceRecord getServiceRecord() {
        return serviceRecord;
    }

    public void setServiceRecord(ServiceRecord serviceRecord) {
        this.serviceRecord = serviceRecord;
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

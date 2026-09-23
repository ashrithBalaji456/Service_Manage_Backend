package com.example.servicemanager.controller;

import com.example.servicemanager.dto.DashboardResponse;
import com.example.servicemanager.dto.ServiceResponse;
import com.example.servicemanager.dto.VehicleResponse;
import com.example.servicemanager.service.ServiceRecordService;
import com.example.servicemanager.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class DashboardController {

    private final VehicleService vehicleService;
    private final ServiceRecordService serviceRecordService;

    @Autowired
    public DashboardController(VehicleService vehicleService, ServiceRecordService serviceRecordService) {
        this.vehicleService = vehicleService;
        this.serviceRecordService = serviceRecordService;
    }

    @GetMapping({"/api/v1/dashboard", "/api/dashboard"})
    public ResponseEntity<DashboardResponse> getDashboard() {
        DashboardResponse response = vehicleService.getDashboard();
        return ResponseEntity.ok(response);
    }

    @GetMapping({"/api/v1/statistics/most-serviced", "/api/statistics/most-serviced", "/statistics/most-serviced"})
    public ResponseEntity<VehicleResponse> getMostServicedVehicle() {
        VehicleResponse response = serviceRecordService.getMostServicedVehicle();
        return ResponseEntity.ok(response);
    }

    @GetMapping({"/api/v1/statistics/highest-cost", "/api/statistics/highest-cost", "/statistics/highest-cost"})
    public ResponseEntity<ServiceResponse> getHighestCostService() {
        ServiceResponse response = serviceRecordService.getHighestCostService();
        return ResponseEntity.ok(response);
    }

    @GetMapping({"/api/v1/statistics/average-cost", "/api/statistics/average-cost", "/statistics/average-cost"})
    public ResponseEntity<Double> getAverageServiceCost() {
        Double response = serviceRecordService.getAverageServiceCost();
        return ResponseEntity.ok(response);
    }

    @GetMapping({"/api/v1/statistics/total-cost", "/api/statistics/total-cost", "/statistics/total-cost"})
    public ResponseEntity<Double> getTotalServiceCost() {
        Double response = serviceRecordService.getTotalServiceCost();
        return ResponseEntity.ok(response);
    }
}

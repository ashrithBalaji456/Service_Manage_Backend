package com.example.servicemanager.controller;

import com.example.servicemanager.dto.ServiceRequest;
import com.example.servicemanager.dto.ServiceResponse;
import com.example.servicemanager.service.ServiceRecordService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/v1/vehicles/{vehicleId}", "/api/vehicles/{vehicleId}"})
@CrossOrigin(origins = "*")
public class ServiceRecordController {

    private final ServiceRecordService serviceRecordService;

    @Autowired
    public ServiceRecordController(ServiceRecordService serviceRecordService) {
        this.serviceRecordService = serviceRecordService;
    }

    @PostMapping("/service")
    public ResponseEntity<ServiceResponse> addServiceRecord(
            @PathVariable Long vehicleId,
            @Valid @RequestBody ServiceRequest request) {
        ServiceResponse response = serviceRecordService.addServiceRecord(vehicleId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/history")
    public ResponseEntity<List<ServiceResponse>> getServiceHistory(@PathVariable Long vehicleId) {
        List<ServiceResponse> response = serviceRecordService.getServiceHistory(vehicleId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/last-service")
    public ResponseEntity<ServiceResponse> getLastService(@PathVariable Long vehicleId) {
        ServiceResponse response = serviceRecordService.getLastService(vehicleId);
        return ResponseEntity.ok(response);
    }
}

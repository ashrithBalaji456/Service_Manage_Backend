package com.example.servicemanager.controller;

import com.example.servicemanager.dto.MileageUpdateRequest;
import com.example.servicemanager.dto.VehicleRequest;
import com.example.servicemanager.dto.VehicleResponse;
import com.example.servicemanager.service.VehicleService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/v1/vehicles", "/api/vehicles"})
@CrossOrigin(origins = "*") // Enable CORS for easier frontend integration later
public class VehicleController {

    private final VehicleService vehicleService;

    @Autowired
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ResponseEntity<VehicleResponse> addVehicle(@Valid @RequestBody VehicleRequest request) {
        VehicleResponse response = vehicleService.createVehicle(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<VehicleResponse>> getAllVehicles(
            @PageableDefault(size = 10) Pageable pageable) {
        Page<VehicleResponse> response = vehicleService.getAllVehicles(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> getVehicleById(@PathVariable Long id) {
        VehicleResponse response = vehicleService.getVehicleById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleResponse> updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody VehicleRequest request) {
        VehicleResponse response = vehicleService.updateVehicle(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/mileage")
    public ResponseEntity<VehicleResponse> updateMileage(
            @PathVariable Long id,
            @Valid @RequestBody MileageUpdateRequest request) {
        VehicleResponse response = vehicleService.updateMileage(id, request.getCurrentMileage());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/informed")
    public ResponseEntity<VehicleResponse> markAsInformed(@PathVariable Long id) {
        VehicleResponse response = vehicleService.markAsInformed(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/quick-complete")
    public ResponseEntity<VehicleResponse> quickCompleteService(@PathVariable Long id) {
        VehicleResponse response = vehicleService.quickCompleteService(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/due-this-week")
    public ResponseEntity<List<VehicleResponse>> getVehiclesDueThisWeek() {
        List<VehicleResponse> response = vehicleService.getVehiclesDueThisWeek();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<VehicleResponse>> getOverdueVehicles() {
        List<VehicleResponse> response = vehicleService.getOverdueVehicles();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/due-by-mileage")
    public ResponseEntity<List<VehicleResponse>> getVehiclesDueByMileage() {
        List<VehicleResponse> response = vehicleService.getVehiclesDueByMileage();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/garage/{garageName}")
    public ResponseEntity<List<VehicleResponse>> getVehiclesByGarage(@PathVariable String garageName) {
        List<VehicleResponse> response = vehicleService.getVehiclesByGarage(garageName);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<VehicleResponse>> searchVehicles(
            @RequestParam(required = false) String number,
            @RequestParam(required = false) String owner) {
        List<VehicleResponse> response = vehicleService.searchVehicles(number, owner);
        return ResponseEntity.ok(response);
    }
}

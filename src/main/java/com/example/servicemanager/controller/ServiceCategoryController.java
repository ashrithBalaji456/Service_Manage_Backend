package com.example.servicemanager.controller;

import com.example.servicemanager.dto.ServiceCategoryRequest;
import com.example.servicemanager.dto.ServiceCategoryResponse;
import com.example.servicemanager.enums.VehicleType;
import com.example.servicemanager.service.ServiceCategoryService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/v1/categories", "/api/categories"})
@CrossOrigin(origins = "*")
public class ServiceCategoryController {

    private final ServiceCategoryService categoryService;

    @Autowired
    public ServiceCategoryController(ServiceCategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<ServiceCategoryResponse>> getCategories(
            @RequestParam(required = false) VehicleType vehicleType) {
        List<ServiceCategoryResponse> response = categoryService.getCategories(vehicleType);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceCategoryResponse> getCategoryById(@PathVariable Long id) {
        ServiceCategoryResponse response = categoryService.getCategoryById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ServiceCategoryResponse> createCategory(
            @Valid @RequestBody ServiceCategoryRequest request) {
        ServiceCategoryResponse response = categoryService.createCustomCategory(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}

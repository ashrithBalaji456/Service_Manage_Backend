package com.example.servicemanager.service;

import com.example.servicemanager.dto.ServiceCategoryRequest;
import com.example.servicemanager.dto.ServiceCategoryResponse;
import com.example.servicemanager.entity.ServiceCategory;
import com.example.servicemanager.enums.VehicleType;
import com.example.servicemanager.exception.ResourceNotFoundException;
import com.example.servicemanager.repository.ServiceCategoryRepository;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServiceCategoryService {

    private final ServiceCategoryRepository categoryRepository;

    @Autowired
    public ServiceCategoryService(ServiceCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<ServiceCategoryResponse> getCategories(VehicleType vehicleType) {
        List<ServiceCategory> categories;
        if (vehicleType == null || vehicleType == VehicleType.ALL) {
            categories = categoryRepository.findAllByOrderByNameAsc();
        } else {
            categories = categoryRepository.findByVehicleTypeInOrderByNameAsc(
                    Arrays.asList(vehicleType, VehicleType.ALL)
            );
        }
        return categories.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ServiceCategoryResponse getCategoryById(Long id) {
        ServiceCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
        return toResponse(category);
    }

    public ServiceCategoryResponse createCustomCategory(ServiceCategoryRequest request) {
        if (categoryRepository.existsByNameIgnoreCaseAndVehicleType(request.getName().trim(), request.getVehicleType())) {
            throw new IllegalArgumentException("A category named '" + request.getName().trim() 
                    + "' already exists for vehicle type " + request.getVehicleType());
        }

        ServiceCategory category = new ServiceCategory(
                request.getName().trim(),
                request.getVehicleType(),
                request.getDescription(),
                true // User-created categories are custom
        );

        ServiceCategory saved = categoryRepository.save(category);
        return toResponse(saved);
    }

    public void deleteCategory(Long id) {
        ServiceCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));

        if (Boolean.FALSE.equals(category.getIsCustom())) {
            throw new IllegalStateException("Default system categories cannot be deleted.");
        }

        categoryRepository.delete(category);
    }

    private ServiceCategoryResponse toResponse(ServiceCategory entity) {
        ServiceCategoryResponse response = new ServiceCategoryResponse();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setVehicleType(entity.getVehicleType());
        response.setDescription(entity.getDescription());
        response.setIsCustom(entity.getIsCustom());
        response.setCreatedAt(entity.getCreatedAt());
        return response;
    }
}

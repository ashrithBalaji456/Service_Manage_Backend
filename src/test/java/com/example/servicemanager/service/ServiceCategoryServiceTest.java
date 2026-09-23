package com.example.servicemanager.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.example.servicemanager.dto.ServiceCategoryRequest;
import com.example.servicemanager.dto.ServiceCategoryResponse;
import com.example.servicemanager.entity.ServiceCategory;
import com.example.servicemanager.enums.VehicleType;
import com.example.servicemanager.repository.ServiceCategoryRepository;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceCategoryServiceTest {

    @Mock
    private ServiceCategoryRepository categoryRepository;

    @InjectMocks
    private ServiceCategoryService categoryService;

    private ServiceCategory defaultCategory;
    private ServiceCategory customCategory;

    @BeforeEach
    void setUp() {
        defaultCategory = new ServiceCategory("Tires", VehicleType.CAR, "Tires replacement", false);
        defaultCategory.setId(1L);

        customCategory = new ServiceCategory("Custom Wrap", VehicleType.CAR, "Vinyl body wrap", true);
        customCategory.setId(2L);
    }

    @Test
    @DisplayName("Should retrieve categories filtered by vehicle type")
    void testGetCategoriesByVehicleType() {
        when(categoryRepository.findByVehicleTypeInOrderByNameAsc(any()))
                .thenReturn(Arrays.asList(defaultCategory));

        List<ServiceCategoryResponse> responses = categoryService.getCategories(VehicleType.CAR);
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("Tires", responses.get(0).getName());
        assertEquals(VehicleType.CAR, responses.get(0).getVehicleType());
    }

    @Test
    @DisplayName("Should successfully create custom category")
    void testCreateCustomCategory() {
        ServiceCategoryRequest request = new ServiceCategoryRequest("Custom Wrap", VehicleType.CAR, "Vinyl wrap");
        when(categoryRepository.existsByNameIgnoreCaseAndVehicleType("Custom Wrap", VehicleType.CAR))
                .thenReturn(false);
        when(categoryRepository.save(any(ServiceCategory.class))).thenReturn(customCategory);

        ServiceCategoryResponse response = categoryService.createCustomCategory(request);
        assertNotNull(response);
        assertEquals("Custom Wrap", response.getName());
        assertTrue(response.getIsCustom());
    }

    @Test
    @DisplayName("Should throw exception when creating duplicate category for same vehicle type")
    void testCreateDuplicateCategoryThrows() {
        ServiceCategoryRequest request = new ServiceCategoryRequest("Tires", VehicleType.CAR, "Tire stuff");
        when(categoryRepository.existsByNameIgnoreCaseAndVehicleType("Tires", VehicleType.CAR))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> categoryService.createCustomCategory(request));
        verify(categoryRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should reject deleting default system category")
    void testDeleteDefaultCategoryThrows() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(defaultCategory));

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> categoryService.deleteCategory(1L));
        assertTrue(ex.getMessage().contains("Default system categories cannot be deleted"));
        verify(categoryRepository, never()).delete(any());
    }

    @Test
    @DisplayName("Should allow deleting user-created custom category")
    void testDeleteCustomCategorySuccess() {
        when(categoryRepository.findById(2L)).thenReturn(Optional.of(customCategory));

        categoryService.deleteCategory(2L);
        verify(categoryRepository, times(1)).delete(customCategory);
    }
}

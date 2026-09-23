package com.example.servicemanager.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.servicemanager.dto.DashboardResponse;
import com.example.servicemanager.dto.VehicleResponse;
import com.example.servicemanager.service.ServiceCategoryService;
import com.example.servicemanager.service.ServiceRecordService;
import com.example.servicemanager.service.VehicleService;
import java.util.Collections;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest({VehicleController.class, ServiceRecordController.class, DashboardController.class, ServiceCategoryController.class})
public class ApiVersioningControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private VehicleService vehicleService;

    @MockBean
    private ServiceRecordService serviceRecordService;

    @MockBean
    private ServiceCategoryService categoryService;

    @Test
    @DisplayName("Should access vehicles via /api/v1/vehicles and legacy /api/vehicles")
    void testVehiclesApiVersioning() throws Exception {
        when(vehicleService.getAllVehicles(any(Pageable.class)))
                .thenReturn(new PageImpl<>(Collections.emptyList()));

        // Versioned v1 endpoint
        mockMvc.perform(get("/api/v1/vehicles"))
                .andExpect(status().isOk());

        // Backward-compatible unversioned endpoint
        mockMvc.perform(get("/api/vehicles"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Should access vehicle by id via /api/v1/vehicles/{id} and legacy /api/vehicles/{id}")
    void testVehicleByIdApiVersioning() throws Exception {
        VehicleResponse response = new VehicleResponse();
        response.setId(1L);
        when(vehicleService.getVehicleById(1L)).thenReturn(response);

        // Versioned v1 endpoint
        mockMvc.perform(get("/api/v1/vehicles/1"))
                .andExpect(status().isOk());

        // Backward-compatible unversioned endpoint
        mockMvc.perform(get("/api/vehicles/1"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Should access service history via /api/v1/vehicles/{vehicleId}/history and legacy /api/vehicles/{vehicleId}/history")
    void testServiceHistoryApiVersioning() throws Exception {
        when(serviceRecordService.getServiceHistory(eq(1L))).thenReturn(Collections.emptyList());

        // Versioned v1 endpoint
        mockMvc.perform(get("/api/v1/vehicles/1/history"))
                .andExpect(status().isOk());

        // Backward-compatible unversioned endpoint
        mockMvc.perform(get("/api/vehicles/1/history"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Should access dashboard via /api/v1/dashboard and legacy /api/dashboard")
    void testDashboardApiVersioning() throws Exception {
        when(vehicleService.getDashboard()).thenReturn(new DashboardResponse());

        // Versioned v1 endpoint
        mockMvc.perform(get("/api/v1/dashboard"))
                .andExpect(status().isOk());

        // Backward-compatible unversioned endpoint
        mockMvc.perform(get("/api/dashboard"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Should access statistics via /api/v1/statistics/... and legacy /api/statistics/...")
    void testStatisticsApiVersioning() throws Exception {
        when(serviceRecordService.getTotalServiceCost()).thenReturn(1500.0);

        // Versioned v1 endpoint
        mockMvc.perform(get("/api/v1/statistics/total-cost"))
                .andExpect(status().isOk());

        // Backward-compatible unversioned endpoint
        mockMvc.perform(get("/api/statistics/total-cost"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Should access categories via /api/v1/categories and legacy /api/categories")
    void testCategoriesApiVersioning() throws Exception {
        when(categoryService.getCategories(any())).thenReturn(Collections.emptyList());

        // Versioned v1 endpoint
        mockMvc.perform(get("/api/v1/categories"))
                .andExpect(status().isOk());

        // Filtered by vehicleType
        mockMvc.perform(get("/api/v1/categories?vehicleType=CAR"))
                .andExpect(status().isOk());

        // Backward-compatible unversioned endpoint
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk());
    }
}

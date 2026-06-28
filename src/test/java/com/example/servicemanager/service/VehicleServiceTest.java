package com.example.servicemanager.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.servicemanager.dto.DashboardResponse;
import com.example.servicemanager.dto.VehicleRequest;
import com.example.servicemanager.dto.VehicleResponse;
import com.example.servicemanager.entity.Vehicle;
import com.example.servicemanager.enums.FuelType;
import com.example.servicemanager.exception.ResourceNotFoundException;
import com.example.servicemanager.repository.ServiceRecordRepository;
import com.example.servicemanager.repository.VehicleRepository;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
public class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private ServiceRecordRepository serviceRecordRepository;

    @InjectMocks
    private VehicleService vehicleService;

    private Vehicle vehicle;
    private VehicleRequest vehicleRequest;

    @BeforeEach
    void setUp() {
        vehicle = new Vehicle();
        vehicle.setId(1L);
        vehicle.setVehicleNumber("AP39AB1234");
        vehicle.setOwnerName("Ashrith");
        vehicle.setOwnerPhone("+919999999999");
        vehicle.setOwnerEmail("ashrith@example.com");
        vehicle.setBrand("Honda");
        vehicle.setModel("Activa 6G");
        vehicle.setFuelType(FuelType.PETROL);
        vehicle.setCurrentMileage(15400);
        vehicle.setGarageName("Sai Motors");
        vehicle.setPurchaseDate(LocalDate.of(2023, 1, 1));

        vehicleRequest = new VehicleRequest();
        vehicleRequest.setVehicleNumber("AP39AB1234");
        vehicleRequest.setOwnerName("Ashrith");
        vehicleRequest.setOwnerPhone("+919999999999");
        vehicleRequest.setOwnerEmail("ashrith@example.com");
        vehicleRequest.setBrand("Honda");
        vehicleRequest.setModel("Activa 6G");
        vehicleRequest.setFuelType(FuelType.PETROL);
        vehicleRequest.setCurrentMileage(15400);
        vehicleRequest.setGarageName("Sai Motors");
        vehicleRequest.setPurchaseDate(LocalDate.of(2023, 1, 1));
    }

    @Test
    void testCreateVehicle() {
        when(vehicleRepository.save(any(Vehicle.class))).thenReturn(vehicle);
        
        VehicleResponse response = vehicleService.createVehicle(vehicleRequest);
        
        assertNotNull(response);
        assertEquals(vehicle.getVehicleNumber(), response.getVehicleNumber());
        assertEquals(vehicle.getOwnerName(), response.getOwnerName());
        verify(vehicleRepository, times(1)).save(any(Vehicle.class));
    }

    @Test
    void testGetVehicleById_Success() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        
        VehicleResponse response = vehicleService.getVehicleById(1L);
        
        assertNotNull(response);
        assertEquals(1L, response.getId());
        verify(vehicleRepository, times(1)).findById(1L);
    }

    @Test
    void testGetVehicleById_NotFound() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> vehicleService.getVehicleById(1L));
        verify(vehicleRepository, times(1)).findById(1L);
    }

    @Test
    void testUpdateMileage() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        when(vehicleRepository.save(any(Vehicle.class))).thenReturn(vehicle);
        
        VehicleResponse response = vehicleService.updateMileage(1L, 16000);
        
        assertNotNull(response);
        assertEquals(16000, vehicle.getCurrentMileage());
        verify(vehicleRepository, times(1)).findById(1L);
        verify(vehicleRepository, times(1)).save(vehicle);
    }

    @Test
    void testGetDashboard() {
        when(vehicleRepository.count()).thenReturn(10L);
        when(vehicleRepository.findVehiclesDueBetween(any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(Collections.emptyList());
        when(vehicleRepository.findOverdueVehicles(any(LocalDate.class)))
                .thenReturn(Collections.emptyList());
        when(serviceRecordRepository.countRecentlyServicedVehicles(any(LocalDate.class)))
                .thenReturn(3L);
        when(serviceRecordRepository.getTotalServiceCost()).thenReturn(15000.0);

        DashboardResponse dashboard = vehicleService.getDashboard();

        assertNotNull(dashboard);
        assertEquals(10L, dashboard.getTotalVehicles());
        assertEquals(0, dashboard.getDueThisWeek());
        assertEquals(0, dashboard.getOverdue());
        assertEquals(3L, dashboard.getRecentlyServiced());
        assertEquals(15000.0, dashboard.getTotalServiceCost());
    }
}

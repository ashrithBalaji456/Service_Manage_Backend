package com.example.servicemanager.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.servicemanager.dto.ServiceRequest;
import com.example.servicemanager.dto.ServiceResponse;
import com.example.servicemanager.entity.ServiceRecord;
import com.example.servicemanager.entity.Vehicle;
import com.example.servicemanager.enums.ServiceType;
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

@ExtendWith(MockitoExtension.class)
public class ServiceRecordServiceTest {

    @Mock
    private ServiceRecordRepository serviceRecordRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private ServiceRecordService serviceRecordService;

    private Vehicle vehicle;
    private ServiceRequest serviceRequest;
    private ServiceRecord serviceRecord;

    @BeforeEach
    void setUp() {
        vehicle = new Vehicle();
        vehicle.setId(1L);
        vehicle.setCurrentMileage(10000);

        serviceRequest = new ServiceRequest();
        serviceRequest.setServiceDate(LocalDate.now());
        serviceRequest.setNextServiceDate(LocalDate.now().plusMonths(6));
        serviceRequest.setMileageAtService(10000);
        serviceRequest.setNextServiceMileage(15000);
        serviceRequest.setServiceCost(1500.0);
        serviceRequest.setServiceType(ServiceType.REGULAR);
        serviceRequest.setRemarks("Engine oil top-up");

        serviceRecord = new ServiceRecord();
        serviceRecord.setId(10L);
        serviceRecord.setVehicle(vehicle);
        serviceRecord.setServiceDate(serviceRequest.getServiceDate());
        serviceRecord.setNextServiceDate(serviceRequest.getNextServiceDate());
        serviceRecord.setMileageAtService(serviceRequest.getMileageAtService());
        serviceRecord.setNextServiceMileage(serviceRequest.getNextServiceMileage());
        serviceRecord.setServiceCost(serviceRequest.getServiceCost());
        serviceRecord.setServiceType(serviceRequest.getServiceType());
        serviceRecord.setRemarks(serviceRequest.getRemarks());
    }

    @Test
    void testAddServiceRecord() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        when(serviceRecordRepository.save(any(ServiceRecord.class))).thenReturn(serviceRecord);

        ServiceResponse response = serviceRecordService.addServiceRecord(1L, serviceRequest);

        assertNotNull(response);
        assertEquals(10L, response.getId());
        assertEquals(1L, response.getVehicleId());
        verify(vehicleRepository, times(1)).findById(1L);
        verify(serviceRecordRepository, times(1)).save(any(ServiceRecord.class));
    }

    @Test
    void testGetLastService() {
        when(vehicleRepository.existsById(1L)).thenReturn(true);
        when(serviceRecordRepository.findFirstByVehicleIdOrderByServiceDateDesc(1L))
                .thenReturn(Optional.of(serviceRecord));

        ServiceResponse response = serviceRecordService.getLastService(1L);

        assertNotNull(response);
        assertEquals(10L, response.getId());
        verify(vehicleRepository, times(1)).existsById(1L);
        verify(serviceRecordRepository, times(1)).findFirstByVehicleIdOrderByServiceDateDesc(1L);
    }

    @Test
    void testGetAverageServiceCost() {
        when(serviceRecordRepository.getAverageServiceCost()).thenReturn(2000.0);
        
        Double avgCost = serviceRecordService.getAverageServiceCost();
        
        assertEquals(2000.0, avgCost);
        verify(serviceRecordRepository, times(1)).getAverageServiceCost();
    }

    @Test
    void testAddServiceRecordWithItemizedCategories() {
        com.example.servicemanager.dto.ServiceItemRequest item1 = 
                new com.example.servicemanager.dto.ServiceItemRequest("Tires & Wheels", "Replaced front tires", 6000.0);
        com.example.servicemanager.dto.ServiceItemRequest item2 = 
                new com.example.servicemanager.dto.ServiceItemRequest("Engine", "Synthetic oil change", 2500.0);
        
        ServiceRequest reqWithItems = new ServiceRequest();
        reqWithItems.setServiceDate(LocalDate.now());
        reqWithItems.setNextServiceDate(LocalDate.now().plusMonths(6));
        reqWithItems.setMileageAtService(12000);
        reqWithItems.setNextServiceMileage(18000);
        reqWithItems.setServiceType(ServiceType.REGULAR);
        reqWithItems.setItems(java.util.Arrays.asList(item1, item2));
        // Note: serviceCost not set, should auto-calculate to 8500.0

        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        when(serviceRecordRepository.save(any(ServiceRecord.class))).thenAnswer(invocation -> {
            ServiceRecord saved = invocation.getArgument(0);
            saved.setId(100L);
            return saved;
        });

        ServiceResponse res = serviceRecordService.addServiceRecord(1L, reqWithItems);

        assertNotNull(res);
        assertEquals(8500.0, res.getServiceCost());
        assertEquals(2, res.getItems().size());
        assertEquals("Tires & Wheels", res.getItems().get(0).getCategoryName());
        assertEquals("Engine", res.getItems().get(1).getCategoryName());
    }
}

package com.example.servicemanager.service;

import com.example.servicemanager.dto.ServiceRequest;
import com.example.servicemanager.dto.ServiceResponse;
import com.example.servicemanager.dto.VehicleResponse;
import com.example.servicemanager.entity.ServiceRecord;
import com.example.servicemanager.entity.Vehicle;
import com.example.servicemanager.exception.ResourceNotFoundException;
import com.example.servicemanager.mapper.ServiceRecordMapper;
import com.example.servicemanager.mapper.VehicleMapper;
import com.example.servicemanager.repository.ServiceRecordRepository;
import com.example.servicemanager.repository.VehicleRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServiceRecordService {

    private final ServiceRecordRepository serviceRecordRepository;
    private final VehicleRepository vehicleRepository;

    @Autowired
    public ServiceRecordService(ServiceRecordRepository serviceRecordRepository,
                                VehicleRepository vehicleRepository) {
        this.serviceRecordRepository = serviceRecordRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public ServiceResponse addServiceRecord(Long vehicleId, ServiceRequest request) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id " + vehicleId));

        if ((request.getServiceCost() == null || request.getServiceCost() <= 0) 
                && request.getItems() != null && !request.getItems().isEmpty()) {
            double itemsTotal = request.getItems().stream()
                    .mapToDouble(item -> item.getCost() != null ? item.getCost() : 0.0)
                    .sum();
            request.setServiceCost(itemsTotal);
        } else if (request.getServiceCost() == null) {
            request.setServiceCost(0.0);
        }

        ServiceRecord record = ServiceRecordMapper.toEntity(request);
        vehicle.addServiceRecord(record);
        
        // Reset the informed status for the new service cycle
        vehicle.setServiceInformed(false);
        
        // Also update vehicle's current mileage if the service mileage is higher
        if (record.getMileageAtService() > vehicle.getCurrentMileage()) {
            vehicle.setCurrentMileage(record.getMileageAtService());
        }
        vehicleRepository.save(vehicle);

        ServiceRecord savedRecord = serviceRecordRepository.save(record);
        return ServiceRecordMapper.toResponse(savedRecord);
    }


    @Transactional(readOnly = true)
    public List<ServiceResponse> getServiceHistory(Long vehicleId) {
        if (!vehicleRepository.existsById(vehicleId)) {
            throw new ResourceNotFoundException("Vehicle not found with id " + vehicleId);
        }
        return serviceRecordRepository.findByVehicleIdOrderByServiceDateDesc(vehicleId).stream()
                .map(ServiceRecordMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ServiceResponse getLastService(Long vehicleId) {
        if (!vehicleRepository.existsById(vehicleId)) {
            throw new ResourceNotFoundException("Vehicle not found with id " + vehicleId);
        }
        ServiceRecord latest = serviceRecordRepository.findFirstByVehicleIdOrderByServiceDateDesc(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("No service history found for vehicle id " + vehicleId));
        return ServiceRecordMapper.toResponse(latest);
    }

    @Transactional(readOnly = true)
    public VehicleResponse getMostServicedVehicle() {
        List<Vehicle> list = serviceRecordRepository.findMostServicedVehicles(PageRequest.of(0, 1));
        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No service records found in the system");
        }
        return VehicleMapper.toResponse(list.get(0));
    }

    @Transactional(readOnly = true)
    public ServiceResponse getHighestCostService() {
        List<ServiceRecord> list = serviceRecordRepository.findHighestCostServiceRecords(PageRequest.of(0, 1));
        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No service records found in the system");
        }
        return ServiceRecordMapper.toResponse(list.get(0));
    }

    @Transactional(readOnly = true)
    public Double getAverageServiceCost() {
        Double avg = serviceRecordRepository.getAverageServiceCost();
        return avg != null ? avg : 0.0;
    }

    @Transactional(readOnly = true)
    public Double getTotalServiceCost() {
        Double total = serviceRecordRepository.getTotalServiceCost();
        return total != null ? total : 0.0;
    }
}

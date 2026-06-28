package com.example.servicemanager.service;

import com.example.servicemanager.dto.DashboardResponse;
import com.example.servicemanager.dto.VehicleRequest;
import com.example.servicemanager.dto.VehicleResponse;
import com.example.servicemanager.entity.Vehicle;
import com.example.servicemanager.entity.ServiceRecord;
import com.example.servicemanager.exception.ResourceNotFoundException;
import com.example.servicemanager.mapper.VehicleMapper;
import com.example.servicemanager.repository.ServiceRecordRepository;
import com.example.servicemanager.repository.VehicleRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final ServiceRecordRepository serviceRecordRepository;

    @Autowired
    public VehicleService(VehicleRepository vehicleRepository, ServiceRecordRepository serviceRecordRepository) {
        this.vehicleRepository = vehicleRepository;
        this.serviceRecordRepository = serviceRecordRepository;
    }

    @org.springframework.transaction.annotation.Transactional
    public VehicleResponse createVehicle(VehicleRequest request) {
        Vehicle vehicle = VehicleMapper.toEntity(request);
        
        // If first service cost is provided, create the first service record
        if (vehicle.getFirstServiceCost() != null && vehicle.getFirstServiceCost() > 0) {
            ServiceRecord firstRecord = new ServiceRecord();
            LocalDate serviceDate = vehicle.getPurchaseDate() != null ? vehicle.getPurchaseDate() : LocalDate.now();
            firstRecord.setServiceDate(serviceDate);
            firstRecord.setMileageAtService(0);
            firstRecord.setNextServiceDate(serviceDate.plusMonths(6));
            firstRecord.setNextServiceMileage(5000);
            firstRecord.setServiceCost(vehicle.getFirstServiceCost());
            firstRecord.setServiceType(com.example.servicemanager.enums.ServiceType.REGULAR);
            firstRecord.setRemarks("First Service");
            vehicle.addServiceRecord(firstRecord);
        }
        
        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return VehicleMapper.toResponse(savedVehicle);
    }

    @Transactional(readOnly = true)
    public VehicleResponse getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id " + id));
        return VehicleMapper.toResponse(vehicle);
    }

    public VehicleResponse updateVehicle(Long id, VehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id " + id));
        VehicleMapper.updateEntity(vehicle, request);
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        return VehicleMapper.toResponse(updatedVehicle);
    }

    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicle not found with id " + id);
        }
        vehicleRepository.deleteById(id);
    }

    public VehicleResponse updateMileage(Long id, Integer currentMileage) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id " + id));
        vehicle.setCurrentMileage(currentMileage);
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        return VehicleMapper.toResponse(updatedVehicle);
    }

    public VehicleResponse markAsInformed(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id " + id));
        vehicle.setServiceInformed(true);
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        return VehicleMapper.toResponse(updatedVehicle);
    }

    @org.springframework.transaction.annotation.Transactional
    public VehicleResponse quickCompleteService(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id " + id));

        ServiceRecord record = new ServiceRecord();
        LocalDate today = LocalDate.now();
        record.setServiceDate(today);
        record.setMileageAtService(vehicle.getCurrentMileage());
        record.setNextServiceDate(today.plusMonths(6));
        record.setNextServiceMileage(vehicle.getCurrentMileage() + 5000);
        record.setServiceCost(0.0);
        record.setServiceType(com.example.servicemanager.enums.ServiceType.REGULAR);
        record.setRemarks("Quick complete service reminder");

        vehicle.addServiceRecord(record);
        vehicle.setServiceInformed(false);

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        return VehicleMapper.toResponse(updatedVehicle);
    }

    @Transactional(readOnly = true)
    public Page<VehicleResponse> getAllVehicles(Pageable pageable) {
        Sort sort = pageable.getSort();
        Sort.Order nextServiceDateOrder = sort.getOrderFor("nextServiceDate");

        Page<Vehicle> vehicles;
        if (nextServiceDateOrder != null) {
            // We intercept the sorting by nextServiceDate and use custom queries
            Pageable newPageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize());
            if (nextServiceDateOrder.isAscending()) {
                vehicles = vehicleRepository.findAllOrderByNextServiceDateAsc(newPageable);
            } else {
                vehicles = vehicleRepository.findAllOrderByNextServiceDateDesc(newPageable);
            }
        } else {
            vehicles = vehicleRepository.findAll(pageable);
        }

        return vehicles.map(VehicleMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> searchVehicles(String number, String owner) {
        List<Vehicle> vehicles = new ArrayList<>();
        if (number != null && !number.trim().isEmpty()) {
            vehicles.addAll(vehicleRepository.findByVehicleNumberContainingIgnoreCase(number));
        } else if (owner != null && !owner.trim().isEmpty()) {
            vehicles.addAll(vehicleRepository.findByOwnerNameContainingIgnoreCase(owner));
        } else {
            vehicles = vehicleRepository.findAll();
        }
        return vehicles.stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> getVehiclesByGarage(String garageName) {
        return vehicleRepository.findByGarageNameContainingIgnoreCase(garageName).stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> getVehiclesDueThisWeek() {
        LocalDate today = LocalDate.now();
        return vehicleRepository.findVehiclesDueBetween(today, today.plusDays(7)).stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> getOverdueVehicles() {
        return vehicleRepository.findOverdueVehicles(LocalDate.now()).stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> getVehiclesDueByMileage() {
        return vehicleRepository.findVehiclesDueByMileage().stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DashboardResponse getDashboard() {
        long totalVehicles = vehicleRepository.count();
        long dueThisWeek = getVehiclesDueThisWeek().size();
        long overdue = getOverdueVehicles().size();
        
        // Let's assume recently serviced means serviced in the last 30 days
        LocalDate thirtyDaysAgo = LocalDate.now().minusDays(30);
        long recentlyServiced = serviceRecordRepository.countRecentlyServicedVehicles(thirtyDaysAgo);

        Double totalCost = serviceRecordRepository.getTotalServiceCost();
        double totalServiceCost = totalCost != null ? totalCost : 0.0;

        return new DashboardResponse(totalVehicles, dueThisWeek, overdue, recentlyServiced, totalServiceCost);
    }
}

package com.example.servicemanager.mapper;

import com.example.servicemanager.dto.VehicleRequest;
import com.example.servicemanager.dto.VehicleResponse;
import com.example.servicemanager.entity.ServiceRecord;
import com.example.servicemanager.entity.Vehicle;
import java.time.LocalDate;
import java.util.Comparator;

public class VehicleMapper {

    public static Vehicle toEntity(VehicleRequest request) {
        if (request == null) {
            return null;
        }
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setOwnerName(request.getOwnerName());
        vehicle.setOwnerPhone(request.getOwnerPhone());
        vehicle.setOwnerEmail(request.getOwnerEmail());
        vehicle.setBrand(request.getBrand());
        vehicle.setModel(request.getModel());
        vehicle.setFuelType(request.getFuelType());
        if (request.getVehicleType() != null) {
            vehicle.setVehicleType(request.getVehicleType());
        }
        vehicle.setCurrentMileage(request.getCurrentMileage());
        vehicle.setGarageName(request.getGarageName());
        vehicle.setPurchaseDate(request.getPurchaseDate());
        vehicle.setFirstServiceCost(request.getFirstServiceCost());
        return vehicle;
    }

    public static void updateEntity(Vehicle vehicle, VehicleRequest request) {
        if (vehicle == null || request == null) {
            return;
        }
        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setOwnerName(request.getOwnerName());
        vehicle.setOwnerPhone(request.getOwnerPhone());
        vehicle.setOwnerEmail(request.getOwnerEmail());
        vehicle.setBrand(request.getBrand());
        vehicle.setModel(request.getModel());
        vehicle.setFuelType(request.getFuelType());
        if (request.getVehicleType() != null) {
            vehicle.setVehicleType(request.getVehicleType());
        }
        vehicle.setCurrentMileage(request.getCurrentMileage());
        vehicle.setGarageName(request.getGarageName());
        vehicle.setPurchaseDate(request.getPurchaseDate());
        vehicle.setFirstServiceCost(request.getFirstServiceCost());
    }

    public static VehicleResponse toResponse(Vehicle vehicle) {
        if (vehicle == null) {
            return null;
        }
        VehicleResponse response = new VehicleResponse();
        response.setId(vehicle.getId());
        response.setVehicleNumber(vehicle.getVehicleNumber());
        response.setOwnerName(vehicle.getOwnerName());
        response.setOwnerPhone(vehicle.getOwnerPhone());
        response.setOwnerEmail(vehicle.getOwnerEmail());
        response.setServiceInformed(vehicle.getServiceInformed());
        response.setFirstServiceCost(vehicle.getFirstServiceCost());
        response.setBrand(vehicle.getBrand());
        response.setModel(vehicle.getModel());
        response.setFuelType(vehicle.getFuelType());
        response.setVehicleType(vehicle.getVehicleType());
        response.setCurrentMileage(vehicle.getCurrentMileage());
        response.setGarageName(vehicle.getGarageName());
        response.setPurchaseDate(vehicle.getPurchaseDate());
        response.setCreatedAt(vehicle.getCreatedAt());

        // Find the latest service record to determine schedule details
        ServiceRecord latestRecord = vehicle.getServiceRecords().stream()
                .max(Comparator.comparing(ServiceRecord::getServiceDate))
                .orElse(null);

        if (latestRecord != null) {
            response.setLastServiceDate(latestRecord.getServiceDate());
            response.setNextServiceDate(latestRecord.getNextServiceDate());
            response.setNextServiceMileage(latestRecord.getNextServiceMileage());

            // Compute status
            LocalDate today = LocalDate.now();
            if (latestRecord.getNextServiceDate().isBefore(today)) {
                response.setServiceStatus("OVERDUE");
            } else if (vehicle.getCurrentMileage() != null && latestRecord.getNextServiceMileage() != null 
                    && vehicle.getCurrentMileage() >= latestRecord.getNextServiceMileage()) {
                response.setServiceStatus("DUE_BY_MILEAGE");
            } else if (!latestRecord.getNextServiceDate().isBefore(today) 
                    && !latestRecord.getNextServiceDate().isAfter(today.plusDays(7))) {
                response.setServiceStatus("DUE_THIS_WEEK");
            } else {
                response.setServiceStatus("OK");
            }
        } else {
            response.setServiceStatus("OK");
        }

        return response;
    }
}

package com.example.servicemanager.mapper;

import com.example.servicemanager.dto.ServiceRequest;
import com.example.servicemanager.dto.ServiceResponse;
import com.example.servicemanager.entity.ServiceRecord;

public class ServiceRecordMapper {

    public static ServiceRecord toEntity(ServiceRequest request) {
        if (request == null) {
            return null;
        }
        ServiceRecord record = new ServiceRecord();
        record.setServiceDate(request.getServiceDate());
        record.setNextServiceDate(request.getNextServiceDate());
        record.setMileageAtService(request.getMileageAtService());
        record.setNextServiceMileage(request.getNextServiceMileage());
        record.setServiceCost(request.getServiceCost());
        record.setServiceType(request.getServiceType());
        record.setRemarks(request.getRemarks());
        return record;
    }

    public static ServiceResponse toResponse(ServiceRecord record) {
        if (record == null) {
            return null;
        }
        ServiceResponse response = new ServiceResponse();
        response.setId(record.getId());
        if (record.getVehicle() != null) {
            response.setVehicleId(record.getVehicle().getId());
        }
        response.setServiceDate(record.getServiceDate());
        response.setNextServiceDate(record.getNextServiceDate());
        response.setMileageAtService(record.getMileageAtService());
        response.setNextServiceMileage(record.getNextServiceMileage());
        response.setServiceCost(record.getServiceCost());
        response.setServiceType(record.getServiceType());
        response.setRemarks(record.getRemarks());
        return response;
    }
}

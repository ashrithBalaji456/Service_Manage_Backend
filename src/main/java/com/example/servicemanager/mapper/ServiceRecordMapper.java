package com.example.servicemanager.mapper;

import com.example.servicemanager.dto.ServiceItemRequest;
import com.example.servicemanager.dto.ServiceItemResponse;
import com.example.servicemanager.dto.ServiceRequest;
import com.example.servicemanager.dto.ServiceResponse;
import com.example.servicemanager.entity.ServiceRecord;
import com.example.servicemanager.entity.ServiceRecordItem;
import java.util.List;
import java.util.stream.Collectors;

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

        if (request.getItems() != null && !request.getItems().isEmpty()) {
            for (ServiceItemRequest itemReq : request.getItems()) {
                ServiceRecordItem item = new ServiceRecordItem(
                        itemReq.getCategoryName(),
                        itemReq.getPartsUpdated(),
                        itemReq.getCost()
                );
                record.addItem(item);
            }
        }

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

        if (record.getItems() != null && !record.getItems().isEmpty()) {
            List<ServiceItemResponse> itemResponses = record.getItems().stream()
                    .map(item -> new ServiceItemResponse(
                            item.getId(),
                            item.getCategoryName(),
                            item.getPartsUpdated(),
                            item.getCost()
                    ))
                    .collect(Collectors.toList());
            response.setItems(itemResponses);
        }

        return response;
    }
}

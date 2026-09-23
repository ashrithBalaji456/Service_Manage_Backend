package com.example.servicemanager.repository;

import com.example.servicemanager.entity.ServiceCategory;
import com.example.servicemanager.enums.VehicleType;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceCategoryRepository extends JpaRepository<ServiceCategory, Long> {

    List<ServiceCategory> findByVehicleTypeInOrderByNameAsc(Collection<VehicleType> vehicleTypes);

    List<ServiceCategory> findAllByOrderByNameAsc();

    boolean existsByNameIgnoreCaseAndVehicleType(String name, VehicleType vehicleType);
}

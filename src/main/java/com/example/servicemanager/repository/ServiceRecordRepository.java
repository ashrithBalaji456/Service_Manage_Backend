package com.example.servicemanager.repository;

import com.example.servicemanager.entity.ServiceRecord;
import com.example.servicemanager.entity.Vehicle;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {

    List<ServiceRecord> findByVehicleIdOrderByServiceDateDesc(Long vehicleId);

    Optional<ServiceRecord> findFirstByVehicleIdOrderByServiceDateDesc(Long vehicleId);

    // Get the vehicle with the most service records
    @Query("SELECT v FROM Vehicle v JOIN v.serviceRecords sr GROUP BY v ORDER BY COUNT(sr) DESC")
    List<Vehicle> findMostServicedVehicles(Pageable pageable);

    // Get the service record with the highest cost
    @Query("SELECT sr FROM ServiceRecord sr ORDER BY sr.serviceCost DESC")
    List<ServiceRecord> findHighestCostServiceRecords(Pageable pageable);

    // Calculate the average service cost across all records
    @Query("SELECT AVG(sr.serviceCost) FROM ServiceRecord sr")
    Double getAverageServiceCost();

    // Calculate the total service cost across all records
    @Query("SELECT SUM(sr.serviceCost) FROM ServiceRecord sr")
    Double getTotalServiceCost();

    // Count distinct vehicles serviced in the last N days
    @Query("SELECT COUNT(DISTINCT sr.vehicle) FROM ServiceRecord sr WHERE sr.serviceDate >= :startDate")
    long countRecentlyServicedVehicles(@Param("startDate") LocalDate startDate);
}

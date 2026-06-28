package com.example.servicemanager.repository;

import com.example.servicemanager.entity.Vehicle;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByVehicleNumberContainingIgnoreCase(String vehicleNumber);

    List<Vehicle> findByOwnerNameContainingIgnoreCase(String ownerName);

    List<Vehicle> findByGarageNameContainingIgnoreCase(String garageName);

    // Find vehicles due in a date range based on their latest service record's nextServiceDate
    @Query("SELECT DISTINCT v FROM Vehicle v JOIN v.serviceRecords sr " +
           "WHERE sr.serviceDate = (SELECT MAX(sr2.serviceDate) FROM ServiceRecord sr2 WHERE sr2.vehicle = v) " +
           "AND sr.nextServiceDate >= :startDate AND sr.nextServiceDate <= :endDate")
    List<Vehicle> findVehiclesDueBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    // Find overdue vehicles based on latest service record's nextServiceDate being before today
    @Query("SELECT DISTINCT v FROM Vehicle v JOIN v.serviceRecords sr " +
           "WHERE sr.serviceDate = (SELECT MAX(sr2.serviceDate) FROM ServiceRecord sr2 WHERE sr2.vehicle = v) " +
           "AND sr.nextServiceDate < :today")
    List<Vehicle> findOverdueVehicles(@Param("today") LocalDate today);

    // Find vehicles due by mileage (currentMileage >= nextServiceMileage from latest service record)
    @Query("SELECT DISTINCT v FROM Vehicle v JOIN v.serviceRecords sr " +
           "WHERE sr.serviceDate = (SELECT MAX(sr2.serviceDate) FROM ServiceRecord sr2 WHERE sr2.vehicle = v) " +
           "AND v.currentMileage >= sr.nextServiceMileage")
    List<Vehicle> findVehiclesDueByMileage();

    // Query supporting ordering by next service date ASC
    @Query("SELECT v FROM Vehicle v LEFT JOIN v.serviceRecords sr " +
           "WHERE sr.id IS NULL OR sr.serviceDate = (SELECT MAX(sr2.serviceDate) FROM ServiceRecord sr2 WHERE sr2.vehicle = v) " +
           "ORDER BY sr.nextServiceDate ASC NULLS LAST")
    Page<Vehicle> findAllOrderByNextServiceDateAsc(Pageable pageable);

    // Query supporting ordering by next service date DESC
    @Query("SELECT v FROM Vehicle v LEFT JOIN v.serviceRecords sr " +
           "WHERE sr.id IS NULL OR sr.serviceDate = (SELECT MAX(sr2.serviceDate) FROM ServiceRecord sr2 WHERE sr2.vehicle = v) " +
           "ORDER BY sr.nextServiceDate DESC NULLS LAST")
    Page<Vehicle> findAllOrderByNextServiceDateDesc(Pageable pageable);
}

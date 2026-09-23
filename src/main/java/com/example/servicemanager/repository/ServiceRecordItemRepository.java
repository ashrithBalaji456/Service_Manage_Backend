package com.example.servicemanager.repository;

import com.example.servicemanager.entity.ServiceRecordItem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceRecordItemRepository extends JpaRepository<ServiceRecordItem, Long> {

    List<ServiceRecordItem> findByServiceRecordId(Long serviceRecordId);
}

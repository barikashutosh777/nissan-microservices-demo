package com.demo.warehouse_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.warehouse_service.entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
}

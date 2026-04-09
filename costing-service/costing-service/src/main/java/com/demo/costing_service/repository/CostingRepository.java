package com.demo.costing_service.repository;

import com.demo.costing_service.entity.Costing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CostingRepository extends JpaRepository<Costing, Long> {
}

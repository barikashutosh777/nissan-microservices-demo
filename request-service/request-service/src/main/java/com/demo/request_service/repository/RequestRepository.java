package com.demo.request_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.request_service.entity.Request;

public interface RequestRepository extends JpaRepository<Request, Long> {
}

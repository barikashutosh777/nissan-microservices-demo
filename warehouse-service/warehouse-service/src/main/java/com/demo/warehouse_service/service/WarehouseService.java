package com.demo.warehouse_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demo.warehouse_service.entity.Warehouse;
import com.demo.warehouse_service.repository.WarehouseRepository;

import java.util.List;

@Service
public class WarehouseService {

    @Autowired
    private WarehouseRepository repository;

    public Warehouse add(Warehouse warehouse) {
        return repository.save(warehouse);
    }

    public List<Warehouse> getAll() {
        return repository.findAll();
    }
}

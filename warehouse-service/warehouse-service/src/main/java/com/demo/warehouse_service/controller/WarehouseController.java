package com.demo.warehouse_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.demo.warehouse_service.entity.Warehouse;
import com.demo.warehouse_service.service.WarehouseService;

import java.util.List;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {

    @Autowired
    private WarehouseService service;

    @PostMapping
    public Warehouse add(@RequestBody Warehouse warehouse) {
        return service.add(warehouse);
    }

    @GetMapping
    public List<Warehouse> getAll() {
        return service.getAll();
    }
}

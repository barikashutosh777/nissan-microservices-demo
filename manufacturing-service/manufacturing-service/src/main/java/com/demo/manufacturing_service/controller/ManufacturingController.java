package com.demo.manufacturing_service.controller;

import com.demo.manufacturing_service.service.ManufacturingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/manufacturing")
public class ManufacturingController {

    @Autowired
    private ManufacturingService service;

    @GetMapping("/check")
    public String check() {
        return service.processWithCost();
    }
}

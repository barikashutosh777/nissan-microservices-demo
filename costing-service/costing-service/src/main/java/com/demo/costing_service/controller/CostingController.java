package com.demo.costing_service.controller;

import com.demo.costing_service.service.CostingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cost")
// this is bidut branch
public class CostingController {

    @Autowired
    private CostingService service;

    @GetMapping
    public double getCost(@RequestParam double materialCost,
                          @RequestParam double transportCost) {

        return service.calculate(materialCost, transportCost);
    }
}

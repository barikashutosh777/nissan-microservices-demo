package com.demo.costing_service.service;

import org.springframework.stereotype.Service;

@Service
public class CostingService {

    public double calculate(double materialCost, double transportCost) {
        return materialCost + transportCost + 100; // 100 = manufacturing cost
    }
}

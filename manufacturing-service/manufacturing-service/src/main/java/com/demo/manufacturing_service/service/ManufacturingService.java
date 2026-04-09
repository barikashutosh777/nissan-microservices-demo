package com.demo.manufacturing_service.service;

import com.demo.manufacturing_service.entity.Warehousedto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

@Service
public class ManufacturingService {

    @Autowired
    private RestTemplate restTemplate;

    public String processWithCost() {

        // Step 1: Get warehouse data
        String warehouseUrl = "http://localhost:8082/warehouse";

        ResponseEntity<Warehousedto[]> response =
                restTemplate.getForEntity(warehouseUrl, Warehousedto[].class);

        Warehousedto[] warehouses = response.getBody();

        if (warehouses == null || warehouses.length == 0) {
            return "No Materials → Pending";
        }

        // Step 2: Take first warehouse (simple logic)
        Warehousedto w = warehouses[0];

        double materialCost = w.getCost();
        double transportCost = 200; // static for demo

        // Step 3: Call costing-service
        String costUrl = "http://localhost:8084/cost?materialCost="
                + materialCost + "&transportCost=" + transportCost;

        Double totalCost = restTemplate.getForObject(costUrl, Double.class);

        return "Total Cost: " + totalCost + " → Approved for Manufacturing";
    }
}

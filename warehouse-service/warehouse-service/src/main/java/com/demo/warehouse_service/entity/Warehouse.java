package com.demo.warehouse_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String materialName;
    private int availableQty;
    private double cost;
    private int deliveryDays;
}
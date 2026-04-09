package com.demo.costing_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Costing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double materialCost;
    private double transportCost;
    private double totalCost;
}

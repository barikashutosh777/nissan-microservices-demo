package com.demo.request_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String partName;
    private int quantity;
    private String status;
}

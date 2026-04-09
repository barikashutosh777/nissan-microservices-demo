package com.demo.request_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.demo.request_service.entity.Request;
import com.demo.request_service.service.RequestService;

import java.util.List;

@RestController
@RequestMapping("/requests")
public class RequestController {

    @Autowired
    private RequestService service;

    @PostMapping
    public Request create(@RequestBody Request request) {
        return service.createRequest(request);
    }

    @GetMapping
    public List<Request> getAll() {
        return service.getAllRequests();
    }
}

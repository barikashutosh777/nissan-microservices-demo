package com.demo.request_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demo.request_service.entity.Request;
import com.demo.request_service.repository.RequestRepository;

import java.util.List;

@Service
public class RequestService {

    @Autowired
    private RequestRepository repository;

    public Request createRequest(Request request) {
        request.setStatus("INITIATED");
        return repository.save(request);
    }

    public List<Request> getAllRequests() {
        return repository.findAll();
    }
}

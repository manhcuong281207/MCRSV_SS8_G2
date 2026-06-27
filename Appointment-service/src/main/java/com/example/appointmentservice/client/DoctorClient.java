package com.example.appointmentservice.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "doctor-service", url = "http://localhost:8082")
public interface DoctorClient {

    @GetMapping("/api/doctors")
    List<Object> getAllDoctors();
}

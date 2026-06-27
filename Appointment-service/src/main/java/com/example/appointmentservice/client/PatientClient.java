package com.example.appointmentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "patient-service", url = "http://localhost:8081")
public interface PatientClient {

    @GetMapping("/api/patients")
    List<Object> getAllPatients();
}

package com.example.doctorservice.service;

import com.example.doctorservice.models.dto.DoctorRequestDTO;
import com.example.doctorservice.models.dto.DoctorResponseDTO;

import java.util.List;

public interface DoctorService {

    List<DoctorResponseDTO> getAllDoctors();

    DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO);
}

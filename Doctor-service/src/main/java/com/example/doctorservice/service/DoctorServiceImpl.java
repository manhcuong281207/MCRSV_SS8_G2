package com.example.doctorservice.service;

import com.example.doctorservice.models.dto.DoctorRequestDTO;
import com.example.doctorservice.models.dto.DoctorResponseDTO;
import com.example.doctorservice.models.entitys.Doctor;
import com.example.doctorservice.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    @Override
    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO) {
        Doctor doctor = Doctor.builder()
                .name(requestDTO.getName())
                .specialization(requestDTO.getSpecialization())
                .experienceYears(requestDTO.getExperienceYears())
                .email(requestDTO.getEmail())
                .status(requestDTO.getStatus())
                .build();

        Doctor saved = doctorRepository.save(doctor);
        return toResponseDTO(saved);
    }

    // ── Mapper ──────────────────────────────────────────────────────────────
    private DoctorResponseDTO toResponseDTO(Doctor doctor) {
        return DoctorResponseDTO.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialization(doctor.getSpecialization())
                .build();
    }
}

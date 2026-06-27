package com.example.appointmentservice.controller;

import com.example.appointmentservice.models.dto.AppointmentRequestDTO;
import com.example.appointmentservice.models.dto.AppointmentResponseDTO;
import com.example.appointmentservice.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    /**
     * GET /api/appointments
     * Lấy danh sách tất cả lịch hẹn.
     */
    @GetMapping
    public ResponseEntity<List<AppointmentResponseDTO>> getAllAppointments() {
        List<AppointmentResponseDTO> appointments = appointmentService.getAllAppointments();
        return ResponseEntity.ok(appointments);
    }

    /**
     * POST /api/appointments
     * Tạo mới một lịch hẹn.
     */
    @PostMapping
    @io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker(name = "doctorServiceCB", fallbackMethod = "getDoctorFallback")
    public ResponseEntity<?> createAppointment(
            @Valid @RequestBody AppointmentRequestDTO requestDTO) {
        AppointmentResponseDTO created = appointmentService.createAppointment(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    public ResponseEntity<?> getDoctorFallback(AppointmentRequestDTO requestDTO, Exception e) {
        if (e instanceof com.example.appointmentservice.exception.PatientServiceException) {
            com.example.appointmentservice.models.dto.ApiResponseError error = com.example.appointmentservice.models.dto.ApiResponseError.builder()
                    .message(e.getMessage())
                    .status(503)
                    .error("Patient Service Error")
                    .timestamp(java.time.LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
        }

        com.example.appointmentservice.models.dto.ApiResponseError error = com.example.appointmentservice.models.dto.ApiResponseError.builder()
                .message("Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây")
                .status(503)
                .error("Doctor Service Error")
                .timestamp(java.time.LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
    }
}

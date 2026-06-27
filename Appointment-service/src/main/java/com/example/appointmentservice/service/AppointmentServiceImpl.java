package com.example.appointmentservice.service;

import com.example.appointmentservice.models.dto.AppointmentRequestDTO;
import com.example.appointmentservice.models.dto.AppointmentResponseDTO;
import com.example.appointmentservice.models.entitys.Appointment;
import com.example.appointmentservice.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.appointmentservice.client.DoctorClient;
import com.example.appointmentservice.client.PatientClient;
import com.example.appointmentservice.exception.PatientServiceException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorClient doctorClient;
    private final PatientClient patientClient;

    @Override
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @io.github.resilience4j.retry.annotation.Retry(name = "patientRetry", fallbackMethod = "patientFallback")
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO) {
        // Kiểm tra xem Doctor-Service có đang hoạt động không, nếu không sẽ nhảy vào fallback của CircuitBreaker
        doctorClient.getAllDoctors();

        // Kiểm tra Patient-Service có hoạt động không, nếu lỗi sẽ retry 3 lần
        patientClient.getAllPatients();

        Appointment appointment = Appointment.builder()
                .patientId(requestDTO.getPatientId())
                .doctorId(requestDTO.getDoctorId())
                .appointmentDate(requestDTO.getAppointmentDate())
                .reason(requestDTO.getReason())
                .status(requestDTO.getStatus())
                .build();

        Appointment saved = appointmentRepository.save(appointment);
        return toResponseDTO(saved);
    }

    public AppointmentResponseDTO patientFallback(AppointmentRequestDTO requestDTO, Exception e) {
        throw new PatientServiceException("Hiện tại không thể kiểm tra thông tin bệnh nhân, vui lòng thử lại sau vài giây");
    }

    // ── Mapper ──────────────────────────────────────────────────────────────
    private AppointmentResponseDTO toResponseDTO(Appointment appointment) {
        return AppointmentResponseDTO.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatientId())
                .doctorId(appointment.getDoctorId())
                .appointmentDate(appointment.getAppointmentDate())
                .reason(appointment.getReason())
                .status(appointment.getStatus())
                .build();
    }
}

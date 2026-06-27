package com.example.appointmentservice.service;

import com.example.appointmentservice.models.dto.AppointmentRequestDTO;
import com.example.appointmentservice.models.dto.AppointmentResponseDTO;

import java.util.List;

public interface AppointmentService {

    List<AppointmentResponseDTO> getAllAppointments();

    AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO);
}

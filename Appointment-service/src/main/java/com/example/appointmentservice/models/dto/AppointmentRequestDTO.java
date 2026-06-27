package com.example.appointmentservice.models.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequestDTO {

    @NotNull(message = "ID bệnh nhân không được để trống")
    private Long patientId;

    @NotNull(message = "ID bác sĩ không được để trống")
    private Long doctorId;

    @NotNull(message = "Ngày giờ hẹn khám không được để trống")
    private LocalDateTime appointmentDate;

    @NotBlank(message = "Lý do khám bệnh không được để trống")
    @Size(max = 500, message = "Lý do khám bệnh tối đa 500 ký tự")
    private String reason;

    @NotBlank(message = "Trạng thái không được để trống")
    @Pattern(regexp = "^(PENDING|CONFIRMED|CANCELLED)$", message = "Trạng thái phải là: PENDING, CONFIRMED hoặc CANCELLED")
    private String status;
}

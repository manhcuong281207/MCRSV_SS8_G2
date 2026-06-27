package com.example.appointmentservice.models.entitys;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "ID bệnh nhân không được để trống")
    @Column(nullable = false)
    private Long patientId;

    @NotNull(message = "ID bác sĩ không được để trống")
    @Column(nullable = false)
    private Long doctorId;

    @NotNull(message = "Ngày giờ hẹn khám không được để trống")
    @Column(nullable = false)
    private LocalDateTime appointmentDate;

    @NotBlank(message = "Lý do khám bệnh không được để trống")
    @Size(max = 500, message = "Lý do khám bệnh tối đa 500 ký tự")
    @Column(nullable = false, length = 500)
    private String reason;

    @NotBlank(message = "Trạng thái không được để trống")
    @Pattern(regexp = "^(PENDING|CONFIRMED|CANCELLED)$", message = "Trạng thái phải là: PENDING, CONFIRMED hoặc CANCELLED")
    @Column(nullable = false, length = 20)
    private String status;
}

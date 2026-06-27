package com.example.doctorservice.models.entitys;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "doctors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên bác sĩ không được để trống")
    @Size(min = 2, max = 100, message = "Tên bác sĩ phải từ 2 đến 100 ký tự")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Chuyên khoa không được để trống")
    @Size(max = 100, message = "Chuyên khoa tối đa 100 ký tự")
    @Column(nullable = false, length = 100)
    private String specialization;

    @NotNull(message = "Số năm kinh nghiệm không được để trống")
    @Min(value = 0, message = "Số năm kinh nghiệm phải >= 0")
    @Column(nullable = false)
    private Integer experienceYears;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "Trạng thái không được để trống")
    @Column(nullable = false)
    private Boolean status;
}

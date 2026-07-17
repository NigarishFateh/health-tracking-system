package com.example.health_tracking_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthRecordResponse {

    private Long id;
    private String patientName;
    private Integer age;
    private String gender;
    private Double height;
    private Double weight;
    private String bloodPressure;
    private Integer heartRate;
    private Double bloodSugar;
    private LocalDate date;
}

package com.example.health_tracking_system.service;

import com.example.health_tracking_system.dto.HealthRecordRequest;
import com.example.health_tracking_system.dto.HealthRecordResponse;
import com.example.health_tracking_system.entity.HealthRecord;
import com.example.health_tracking_system.exception.ResourceNotFoundException;
import com.example.health_tracking_system.repository.HealthRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class HealthRecordService {

    private final HealthRecordRepository healthRecordRepository;

    @Transactional
    public HealthRecordResponse create(HealthRecordRequest request) {
        HealthRecord record = mapToEntity(request);
        HealthRecord saved = healthRecordRepository.save(record);
        return mapToResponse(saved);
    }

    public List<HealthRecordResponse> findAll() {
        return healthRecordRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public HealthRecordResponse findById(Long id) {
        HealthRecord record = getRecordOrThrow(id);
        return mapToResponse(record);
    }

    @Transactional
    public HealthRecordResponse update(Long id, HealthRecordRequest request) {
        HealthRecord record = getRecordOrThrow(id);
        applyRequest(record, request);
        HealthRecord updated = healthRecordRepository.save(record);
        return mapToResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        HealthRecord record = getRecordOrThrow(id);
        healthRecordRepository.delete(record);
    }

    private HealthRecord getRecordOrThrow(Long id) {
        return healthRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Health record not found with id: " + id));
    }

    private HealthRecord mapToEntity(HealthRecordRequest request) {
        return HealthRecord.builder()
                .patientName(request.getPatientName())
                .age(request.getAge())
                .gender(request.getGender())
                .height(request.getHeight())
                .weight(request.getWeight())
                .bloodPressure(request.getBloodPressure())
                .heartRate(request.getHeartRate())
                .bloodSugar(request.getBloodSugar())
                .date(request.getDate())
                .build();
    }

    private void applyRequest(HealthRecord record, HealthRecordRequest request) {
        record.setPatientName(request.getPatientName());
        record.setAge(request.getAge());
        record.setGender(request.getGender());
        record.setHeight(request.getHeight());
        record.setWeight(request.getWeight());
        record.setBloodPressure(request.getBloodPressure());
        record.setHeartRate(request.getHeartRate());
        record.setBloodSugar(request.getBloodSugar());
        record.setDate(request.getDate());
    }

    private HealthRecordResponse mapToResponse(HealthRecord record) {
        return HealthRecordResponse.builder()
                .id(record.getId())
                .patientName(record.getPatientName())
                .age(record.getAge())
                .gender(record.getGender())
                .height(record.getHeight())
                .weight(record.getWeight())
                .bloodPressure(record.getBloodPressure())
                .heartRate(record.getHeartRate())
                .bloodSugar(record.getBloodSugar())
                .date(record.getDate())
                .build();
    }
}

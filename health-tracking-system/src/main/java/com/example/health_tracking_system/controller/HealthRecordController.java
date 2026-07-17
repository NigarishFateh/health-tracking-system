package com.example.health_tracking_system.controller;

import com.example.health_tracking_system.dto.HealthRecordRequest;
import com.example.health_tracking_system.dto.HealthRecordResponse;
import com.example.health_tracking_system.service.HealthRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/health-records")
@RequiredArgsConstructor
public class HealthRecordController {

    private final HealthRecordService healthRecordService;

    @PostMapping
    public ResponseEntity<HealthRecordResponse> create(
            @Valid @RequestBody HealthRecordRequest request) {
        HealthRecordResponse response = healthRecordService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<HealthRecordResponse>> findAll() {
        return ResponseEntity.ok(healthRecordService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HealthRecordResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(healthRecordService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HealthRecordResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody HealthRecordRequest request) {
        return ResponseEntity.ok(healthRecordService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        healthRecordService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

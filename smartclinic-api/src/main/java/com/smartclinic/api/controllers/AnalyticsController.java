package com.smartclinic.api.controllers;

import com.smartclinic.api.dtos.DoctorWorkloadResponse;
import com.smartclinic.api.services.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    // A GET request that requires a path variable (the doctor's ID)
    @GetMapping("/doctor/{doctorId}/workload")
    public ResponseEntity<DoctorWorkloadResponse> getDoctorWorkload(@PathVariable Long doctorId) {
        
        DoctorWorkloadResponse response = analyticsService.getDoctorWorkload(doctorId);
        return ResponseEntity.ok(response);
    }
}
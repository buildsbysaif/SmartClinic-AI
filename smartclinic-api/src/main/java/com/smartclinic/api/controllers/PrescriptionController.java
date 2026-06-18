package com.smartclinic.api.controllers;

import com.smartclinic.api.dtos.PrescriptionRequest;
import com.smartclinic.api.dtos.PrescriptionResponse;
import com.smartclinic.api.services.PrescriptionIntelligenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionIntelligenceService prescriptionService;

    // Secure endpoint: Adds a prescription to a specific appointment's medical record
    @PostMapping("/appointment/{appointmentId}")
    public ResponseEntity<PrescriptionResponse> attachPrescription(
            @PathVariable Long appointmentId,
            @RequestBody PrescriptionRequest request) {
        
        PrescriptionResponse response = prescriptionService.addPrescriptionIntelligence(appointmentId, request);
        return ResponseEntity.ok(response);
    }
}
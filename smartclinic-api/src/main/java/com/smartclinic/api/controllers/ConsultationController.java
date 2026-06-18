package com.smartclinic.api.controllers;

import com.smartclinic.api.dtos.ConsultationNoteRequest;
import com.smartclinic.api.dtos.ConsultationSummaryResponse;
import com.smartclinic.api.services.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService consultationService;

    
    @PostMapping("/appointment/{appointmentId}")
    public ResponseEntity<ConsultationSummaryResponse> submitDoctorNotes(
            @PathVariable Long appointmentId,
            @RequestBody ConsultationNoteRequest request) {
        
        ConsultationSummaryResponse response = consultationService.processConsultation(appointmentId, request);
        return ResponseEntity.ok(response);
    }
}
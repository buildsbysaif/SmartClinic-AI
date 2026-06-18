package com.smartclinic.api.controllers;

import com.smartclinic.api.dtos.AppointmentRequest;
import com.smartclinic.api.dtos.AppointmentResponse;
import com.smartclinic.api.dtos.TriageResponse;
import com.smartclinic.api.services.NLPTriageService;
import com.smartclinic.api.services.SchedulingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AppointmentController {

    private final SchedulingService schedulingService;
    private final NLPTriageService nlpTriageService;

    @PostMapping("/book")
    public ResponseEntity<AppointmentResponse> bookAppointment(
            @RequestBody AppointmentRequest request,
            Authentication authentication) {
        
        String patientEmail = authentication.getName();
        AppointmentResponse response = schedulingService.bookAppointment(request, patientEmail);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/triage")
    public ResponseEntity<TriageResponse> receiveTriageData(@RequestBody Map<String, String> payload) {
        
        // Hand the data off to the Service Layer for processing
        TriageResponse aiDecision = nlpTriageService.analyzeAndRoute(
            payload.get("patientName"),
            payload.get("symptoms"),
            payload.get("preferredDate")
        );

        // Return the structured decision back to React
        return ResponseEntity.ok(aiDecision);
    }
}
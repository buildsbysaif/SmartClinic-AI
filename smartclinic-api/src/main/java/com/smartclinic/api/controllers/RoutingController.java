package com.smartclinic.api.controllers;

import com.smartclinic.api.dtos.RoutingRequest;
import com.smartclinic.api.dtos.RoutingResponse;
import com.smartclinic.api.services.RoutingEngineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/routing")
@RequiredArgsConstructor
public class RoutingController {

    private final RoutingEngineService routingEngineService;

    // We secure this endpoint. Only logged-in users with a valid JWT can access it.
    @PostMapping("/analyze")
    public ResponseEntity<RoutingResponse> analyzePatientSymptoms(@RequestBody RoutingRequest request) {
        RoutingResponse aiRecommendation = routingEngineService.analyzeSymptoms(request);
        return ResponseEntity.ok(aiRecommendation);
    }
}
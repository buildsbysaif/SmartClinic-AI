package com.smartclinic.api.services;

import com.smartclinic.api.dtos.RoutingRequest;
import com.smartclinic.api.dtos.RoutingResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoutingEngineServiceTest {

    // Instantiate the service normally, because it has no database dependencies
    private final RoutingEngineService routingEngineService = new RoutingEngineService();

    @Test
    void analyzeSymptoms_ShouldRouteToCardiologist_WhenChestPainPresent() {
        //ARRANGE: Set up the test data
        RoutingRequest request = new RoutingRequest();
        request.setSymptoms("I woke up with severe chest pain today.");

        //ACT: Execute the method
        RoutingResponse response = routingEngineService.analyzeSymptoms(request);

        //ASSERT: Prove the AI made the correct decision
        assertEquals("CARDIOLOGIST", response.getSuggestedSpecialty(), "Did not route to Cardiologist!");
        assertEquals("URGENT", response.getPriorityLevel(), "Priority was not URGENT!");
    }

    @Test
    void analyzeSymptoms_ShouldRouteToDermatologist_WhenRashPresent() {
        // 1. ARRANGE
        RoutingRequest request = new RoutingRequest();
        request.setSymptoms("I have a weird red rash on my arm.");

        // 2. ACT
        RoutingResponse response = routingEngineService.analyzeSymptoms(request);

        // 3. ASSERT
        assertEquals("DERMATOLOGIST", response.getSuggestedSpecialty());
        assertEquals("LOW", response.getPriorityLevel());
    }
}
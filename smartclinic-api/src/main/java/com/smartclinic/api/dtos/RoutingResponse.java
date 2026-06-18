package com.smartclinic.api.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RoutingResponse {
    private String suggestedSpecialty;
    private String priorityLevel; // LOW, MEDIUM, HIGH, URGENT
    private String clinicalExplanation;
}
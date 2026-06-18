package com.smartclinic.api.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TriageResponse {
    private String patientName;
    private String assignedDepartment;
    private String priorityLevel;
    private String assignedDoctor;
    private String message;
}
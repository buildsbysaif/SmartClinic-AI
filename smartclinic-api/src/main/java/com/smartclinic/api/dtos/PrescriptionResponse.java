package com.smartclinic.api.dtos;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class PrescriptionResponse {
    private Long medicalRecordId;
    private String medication;
    private String dosageInstructions;
    private Map<String, String> intelligenceData; // The JSON safety alerts
}
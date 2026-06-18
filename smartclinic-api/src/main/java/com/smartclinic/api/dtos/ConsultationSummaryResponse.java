package com.smartclinic.api.dtos;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class ConsultationSummaryResponse {
    private Long medicalRecordId;
    private String originalNotes;
    private Map<String, String> patientFriendlySummary;
}
package com.smartclinic.api.services;

import com.smartclinic.api.dtos.PrescriptionRequest;
import com.smartclinic.api.dtos.PrescriptionResponse;
import com.smartclinic.api.models.MedicalRecord;
import com.smartclinic.api.repositories.MedicalRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PrescriptionIntelligenceService {

    private final MedicalRecordRepository medicalRecordRepository;

    @Transactional
    public PrescriptionResponse addPrescriptionIntelligence(Long appointmentId, PrescriptionRequest request) {
        
        //Find the Medical Record created in Stage 9 (Null safety enforced)
        MedicalRecord record = medicalRecordRepository.findByAppointmentId(Objects.requireNonNull(appointmentId))
                .orElseThrow(() -> new RuntimeException("Medical record not found. Please submit consultation notes first."));

        //Extract medication data
        String medication = request.getMedicationName().toLowerCase().trim();

        //Run the Simulated AI Drug Intelligence Engine
        Map<String, String> intelligenceMap = generateIntelligence(medication);

        //Update the JSON column in the database
        record.setAiPrescriptionIntelligence(intelligenceMap);
        record = medicalRecordRepository.save(Objects.requireNonNull(record));

        //Build and return the response
        return PrescriptionResponse.builder()
                .medicalRecordId(record.getId())
                .medication(request.getMedicationName())
                .dosageInstructions(request.getDosage() + ", " + request.getFrequency())
                .intelligenceData(intelligenceMap)
                .build();
    }

    //PRIVATE HEURISTIC INTELLIGENCE ENGINE
    private Map<String, String> generateIntelligence(String medication) {
        Map<String, String> alerts = new HashMap<>();

        if (medication.contains("amoxicillin")) {
            alerts.put("clinical_warnings", "Take with a full meal to prevent gastrointestinal distress.");
            alerts.put("allergy_alerts", "CONTRAINDICATED for patients with known Penicillin allergies.");
            alerts.put("common_side_effects", "Nausea, mild rash, diarrhea.");
            alerts.put("ai_safety_status", "Approved with warnings");
        } 
        else if (medication.contains("ibuprofen")) {
            alerts.put("clinical_warnings", "Do not take on an empty stomach. Do not exceed 3200mg per 24 hours.");
            alerts.put("allergy_alerts", "CONTRAINDICATED for patients with NSAID hypersensitivity.");
            alerts.put("common_side_effects", "Heartburn, increased risk of bleeding.");
            alerts.put("ai_safety_status", "Approved with warnings");
        }
        else if (medication.contains("lisinopril")) {
            alerts.put("clinical_warnings", "Monitor blood pressure regularly. May cause dizziness upon standing rapidly.");
            alerts.put("allergy_alerts", "CONTRAINDICATED for patients with previous ACE inhibitor angioedema.");
            alerts.put("common_side_effects", "Persistent dry cough, dizziness, elevated potassium levels.");
            alerts.put("ai_safety_status", "High Monitoring Required");
        }
        else {
            alerts.put("clinical_warnings", "Follow standard pharmacy instructions.");
            alerts.put("allergy_alerts", "Standard allergen panel applies.");
            alerts.put("common_side_effects", "Refer to standard medication insert.");
            alerts.put("ai_safety_status", "Routine Validation");
        }

        return alerts;
    }
}
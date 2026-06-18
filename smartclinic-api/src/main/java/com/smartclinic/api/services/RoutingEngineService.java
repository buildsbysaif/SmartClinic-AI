package com.smartclinic.api.services;

import com.smartclinic.api.dtos.RoutingRequest;
import com.smartclinic.api.dtos.RoutingResponse;
import org.springframework.stereotype.Service;

@Service
public class RoutingEngineService {

    public RoutingResponse analyzeSymptoms(RoutingRequest request) {
        String symptoms = request.getSymptoms().toLowerCase();

        //CARDIOLOGY / URGENT TRAUMA
        if (symptoms.contains("chest pain") || symptoms.contains("heart") || symptoms.contains("breathe")) {
            return RoutingResponse.builder()
                    .suggestedSpecialty("CARDIOLOGIST")
                    .priorityLevel("URGENT")
                    .clinicalExplanation("Symptoms indicate potential cardiovascular distress. Immediate specialized attention is recommended.")
                    .build();
        }

        //NEUROLOGY
        if (symptoms.contains("headache") || symptoms.contains("dizzy") || symptoms.contains("numb")) {
            return RoutingResponse.builder()
                    .suggestedSpecialty("NEUROLOGIST")
                    .priorityLevel("HIGH")
                    .clinicalExplanation("Neurological indicators detected. Requires prompt evaluation.")
                    .build();
        }

        //ORTHOPEDICS
        if (symptoms.contains("bone") || symptoms.contains("back pain") || symptoms.contains("joint") || symptoms.contains("fracture")) {
            return RoutingResponse.builder()
                    .suggestedSpecialty("ORTHOPEDIC")
                    .priorityLevel("MEDIUM")
                    .clinicalExplanation("Musculoskeletal symptoms detected. Routine specialist evaluation recommended.")
                    .build();
        }

        //DERMATOLOGY
        if (symptoms.contains("rash") || symptoms.contains("skin") || symptoms.contains("acne")) {
            return RoutingResponse.builder()
                    .suggestedSpecialty("DERMATOLOGIST")
                    .priorityLevel("LOW")
                    .clinicalExplanation("Dermatological indicators detected. Non-urgent routing applied.")
                    .build();
        }

        //DEFAULT FALLBACK
        return RoutingResponse.builder()
                .suggestedSpecialty("GENERAL_PHYSICIAN")
                .priorityLevel("LOW")
                .clinicalExplanation("Symptoms are generalized. Recommended initial consultation with a General Physician.")
                .build();
    }
}
package com.smartclinic.api.services;

import com.smartclinic.api.dtos.TriageResponse;
import com.smartclinic.api.entities.AIAssessment;
import com.smartclinic.api.repositories.AIAssessmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NLPTriageService {

    //INJECT THE DATABASE REPOSITORY
    private final AIAssessmentRepository assessmentRepository;

    public TriageResponse analyzeAndRoute(String patientName, String symptoms, String date) {
        
        String lowerSymptoms = symptoms.toLowerCase();
        
        String department = "General Medicine";
        String priority = "ROUTINE";
        String doctor = "Dr. Sarah Smith";

        if (lowerSymptoms.contains("chest") || lowerSymptoms.contains("heart") || lowerSymptoms.contains("arm pain")) {
            department = "Cardiology";
            priority = "CRITICAL";
            doctor = "Dr. John Doe";
        } else if (lowerSymptoms.contains("headache") || lowerSymptoms.contains("vision") || lowerSymptoms.contains("nausea") || lowerSymptoms.contains("migraine")) {
            department = "Neurology";
            priority = "HIGH";
            doctor = "Dr. Gregory House";
        } else if (lowerSymptoms.contains("skin") || lowerSymptoms.contains("rash") || lowerSymptoms.contains("itching")) {
            department = "Dermatology";
            priority = "ROUTINE";
            doctor = "Dr. Sandra Lee";
        }

        // Simulate heavy AI processing delay
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        //BUILD THE DATABASE ENTITY
        AIAssessment newAssessment = AIAssessment.builder()
                .patientName(patientName)
                .symptoms(symptoms)
                .preferredDate(date)
                .assignedDepartment(department)
                .priorityLevel(priority)
                .assignedDoctor(doctor)
                .assessmentTime(LocalDateTime.now())
                .build();

        //EXECUTE THE MYSQL INSERT COMMAND
        AIAssessment savedAssessment = assessmentRepository.save(newAssessment);

        //RETURN THE RESPONSE TO REACT
        return TriageResponse.builder()
                .patientName(patientName)
                .assignedDepartment(department)
                .priorityLevel(priority)
                .assignedDoctor(doctor)
                .message("Successfully routed and locked database slot via Hibernate. Tracking ID: DB-AI-" + savedAssessment.getId())
                .build();
    }
}
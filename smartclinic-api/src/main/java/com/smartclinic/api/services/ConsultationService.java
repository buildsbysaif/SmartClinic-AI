package com.smartclinic.api.services;

import com.smartclinic.api.dtos.ConsultationNoteRequest;
import com.smartclinic.api.dtos.ConsultationSummaryResponse;
import com.smartclinic.api.models.Appointment;
import com.smartclinic.api.models.AppointmentStatus;
import com.smartclinic.api.models.MedicalRecord;
import com.smartclinic.api.repositories.AppointmentRepository;
import com.smartclinic.api.repositories.MedicalRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    @Transactional
    public ConsultationSummaryResponse processConsultation(Long appointmentId, ConsultationNoteRequest request) {
        
        //Fetch the Appointment and enforce strict Null Safety for the compiler
        Appointment appointment = appointmentRepository.findById(Objects.requireNonNull(appointmentId))
                .orElseThrow(() -> new RuntimeException("Appointment not found."));

        //The simulated "AI" Jargon Translation Engine
        String rawNotes = request.getClinicalNotes();
        String simplifiedDiagnosis = translateMedicalJargon(rawNotes);

        //Build the JSON structure for the database
        Map<String, String> aiSummary = new HashMap<>();
        aiSummary.put("clinical_jargon_detected", "Yes");
        aiSummary.put("simplified_explanation", simplifiedDiagnosis);
        aiSummary.put("patient_action_required", "Rest and follow prescribed medication timeline.");

        //Create and save the Medical Record
        MedicalRecord record = MedicalRecord.builder()
                .appointment(appointment)
                .doctorNotes(rawNotes)
                .aiPatientSummary(aiSummary)
                .build();

        record = medicalRecordRepository.save(Objects.requireNonNull(record));

        //Update appointment status to COMPLETED
        appointment.setStatus(AppointmentStatus.COMPLETED);
        appointmentRepository.save(appointment);

        //Return the response
        return ConsultationSummaryResponse.builder()
                .medicalRecordId(record.getId())
                .originalNotes(rawNotes)
                .patientFriendlySummary(aiSummary)
                .build();
    }

    //PRIVATE NLP HELPER METHOD 
    private String translateMedicalJargon(String notes) {
        String lowerNotes = notes.toLowerCase();
        
        // A heuristic dictionary for medical translations
        lowerNotes = lowerNotes.replace("acute viral pharyngitis", "a viral throat infection");
        lowerNotes = lowerNotes.replace("erythema", "redness");
        lowerNotes = lowerNotes.replace("edema", "swelling");
        lowerNotes = lowerNotes.replace("hypertension", "high blood pressure");
        lowerNotes = lowerNotes.replace("myocardial infarction", "a heart attack");
        lowerNotes = lowerNotes.replace("allergic rhinitis", "seasonal allergies or hay fever");
        
        return "Based on your visit, you likely have " + lowerNotes + ".";
    }
}
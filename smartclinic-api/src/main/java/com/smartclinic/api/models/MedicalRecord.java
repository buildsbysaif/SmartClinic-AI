package com.smartclinic.api.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "medical_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id", nullable = false, unique = true)
    private Appointment appointment;

    @Column(name = "doctor_notes", columnDefinition = "TEXT")
    private String doctorNotes;

    // This Annotation tells Hibernate to convert this Java Map into a MySQL JSON object
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "ai_patient_summary")
    private Map<String, String> aiPatientSummary;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "ai_prescription_intelligence")
    private Map<String, String> aiPrescriptionIntelligence;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "follow_up_recommendations")
    private Map<String, String> followUpRecommendations;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
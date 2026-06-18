package com.smartclinic.api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "ai_assessments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String patientName;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String symptoms;

    private String preferredDate;
    
    private String assignedDepartment;
    
    private String priorityLevel;
    
    private String assignedDoctor;

    @Column(nullable = false, updatable = false)
    private LocalDateTime assessmentTime;
}
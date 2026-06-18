package com.smartclinic.api.repositories;

import com.smartclinic.api.entities.AIAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AIAssessmentRepository extends JpaRepository<AIAssessment, Long> {
    // Spring Data JPA automatically writes all our INSERT, UPDATE, and SELECT queries!
}
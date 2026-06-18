package com.smartclinic.api.repositories;

import com.smartclinic.api.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    
    // Allows us to find a patient profile by passing their User ID
    Optional<Patient> findByUserId(Long userId);
}
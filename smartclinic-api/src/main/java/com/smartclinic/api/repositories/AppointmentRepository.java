package com.smartclinic.api.repositories;

import com.smartclinic.api.models.Appointment;
import com.smartclinic.api.models.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    
    // Count appointments for a specific doctor on a specific date
    long countByDoctorIdAndSlot_SlotDate(Long doctorId, LocalDate date);

    // Count appointments for a doctor between two dates
    long countByDoctorIdAndSlot_SlotDateBetween(Long doctorId, LocalDate startDate, LocalDate endDate);

    // Count how many appointments a doctor has completed vs pending
    long countByDoctorIdAndStatus(Long doctorId, AppointmentStatus status);
}
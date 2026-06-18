package com.smartclinic.api.repositories;

import com.smartclinic.api.models.Appointment;
import com.smartclinic.api.models.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    
    // 1. Count appointments for a specific doctor on a specific date
    // The underscore (Slot_SlotDate) tells Spring to look inside the 'slot' object for 'slotDate'
    long countByDoctorIdAndSlot_SlotDate(Long doctorId, LocalDate date);

    // 2. Count appointments for a doctor between two dates (e.g., this week)
    long countByDoctorIdAndSlot_SlotDateBetween(Long doctorId, LocalDate startDate, LocalDate endDate);

    // 3. Count how many appointments a doctor has completed vs pending
    long countByDoctorIdAndStatus(Long doctorId, AppointmentStatus status);
}
package com.smartclinic.api.services;

import com.smartclinic.api.dtos.DoctorWorkloadResponse;
import com.smartclinic.api.exceptions.ResourceNotFoundException;
import com.smartclinic.api.models.AppointmentStatus;
import com.smartclinic.api.models.Doctor;
import com.smartclinic.api.repositories.AppointmentRepository;
import com.smartclinic.api.repositories.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects; 

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public DoctorWorkloadResponse getDoctorWorkload(Long doctorId) {
        
        Doctor doctor = doctorRepository.findById(Objects.requireNonNull(doctorId))
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found in database."));

        LocalDate today = LocalDate.now();
        LocalDate endOfWeek = today.plusDays(7);
        Long safeDoctorId = doctor.getId();
        
        long todayCount = appointmentRepository.countByDoctorIdAndSlot_SlotDate(safeDoctorId, today);
        long weekCount = appointmentRepository.countByDoctorIdAndSlot_SlotDateBetween(safeDoctorId, today, endOfWeek);
        long completedCount = appointmentRepository.countByDoctorIdAndStatus(safeDoctorId, AppointmentStatus.COMPLETED);
        long pendingCount = appointmentRepository.countByDoctorIdAndStatus(safeDoctorId, AppointmentStatus.PENDING);

        String insight;
        if (weekCount > 30) {
            insight = "WARNING: Doctor is currently overloaded. Consider routing non-urgent patients to another specialist.";
        } else if (weekCount < 10) {
            insight = "UNDERUTILIZED: Doctor has significant availability. Increase appointment routing priority.";
        } else {
            insight = "OPTIMAL: Doctor is operating at a healthy capacity.";
        }

        return DoctorWorkloadResponse.builder()
                .doctorName(doctor.getFullName())
                .totalAppointmentsToday(todayCount)
                .totalAppointmentsThisWeek(weekCount)
                .completedAppointments(completedCount)
                .pendingAppointments(pendingCount)
                .utilizationInsight(insight)
                .build();
    }
}
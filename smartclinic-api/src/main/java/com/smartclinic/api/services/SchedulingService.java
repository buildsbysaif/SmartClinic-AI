package com.smartclinic.api.services;

import com.smartclinic.api.dtos.AppointmentRequest;
import com.smartclinic.api.dtos.AppointmentResponse;
import com.smartclinic.api.events.AppointmentBookedEvent;
import com.smartclinic.api.exceptions.SlotUnavailableException;
import com.smartclinic.api.models.*;
import com.smartclinic.api.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SchedulingService {

    private final AppointmentRepository appointmentRepository;
    private final AvailabilitySlotRepository slotRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    
    //Inject the event publisher tool
    private final ApplicationEventPublisher eventPublisher; 

    @Transactional
    public AppointmentResponse bookAppointment(AppointmentRequest request, String patientEmail) {
        
        User user = userRepository.findByEmail(patientEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Patient patient = patientRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Patient profile not found."));

        AvailabilitySlot slot = slotRepository.findById(Objects.requireNonNull(request.getSlotId()))
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.getIsBooked()) {
            throw new SlotUnavailableException("Sorry, this slot has already been booked.");
        }

        slot.setIsBooked(true);
        slotRepository.save(slot);

        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(slot.getDoctor())
                .slot(slot)
                .patientSymptoms(request.getSymptoms())
                .aiSuggestedPriority(PriorityLevel.valueOf(request.getAiSuggestedPriority().toUpperCase()))
                .build();

        appointment = appointmentRepository.save(Objects.requireNonNull(appointment));

        
        //FIRE THE ASYNCHRONOUS EVENT
        AppointmentBookedEvent event = new AppointmentBookedEvent(
                this, 
                patientEmail, 
                slot.getDoctor().getFullName(), 
                slot.getSlotDate(), 
                slot.getStartTime()
        );
        eventPublisher.publishEvent(event); // Broadcasts the event to the application

        return AppointmentResponse.builder()
                .appointmentId(appointment.getId())
                .doctorName(slot.getDoctor().getFullName())
                .appointmentDate(slot.getSlotDate())
                .startTime(slot.getStartTime())
                .status(appointment.getStatus().name())
                .build();
    }
}
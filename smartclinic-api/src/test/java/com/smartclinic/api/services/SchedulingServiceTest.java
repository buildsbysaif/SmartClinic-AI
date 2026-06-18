package com.smartclinic.api.services;

import com.smartclinic.api.dtos.AppointmentRequest;
import com.smartclinic.api.exceptions.SlotUnavailableException;
import com.smartclinic.api.models.Appointment;
import com.smartclinic.api.models.AvailabilitySlot;
import com.smartclinic.api.models.Patient;
import com.smartclinic.api.models.User;
import com.smartclinic.api.repositories.AppointmentRepository;
import com.smartclinic.api.repositories.AvailabilitySlotRepository;
import com.smartclinic.api.repositories.PatientRepository;
import com.smartclinic.api.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Tells JUnit to activate Mockito
class SchedulingServiceTest {

    // Create fake clones of our database repositories
    @Mock private AppointmentRepository appointmentRepository;
    @Mock private AvailabilitySlotRepository slotRepository;
    @Mock private PatientRepository patientRepository;
    @Mock private UserRepository userRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    // Inject the fakes directly into the real SchedulingService
    @InjectMocks
    private SchedulingService schedulingService;

    @Test
    @SuppressWarnings("null") 
    void bookAppointment_ShouldThrowException_WhenSlotIsAlreadyBooked() {
        //ARRANGE: Create fake data
        AppointmentRequest request = new AppointmentRequest();
        request.setSlotId(99L);
        request.setSymptoms("Headache");
        request.setAiSuggestedPriority("LOW");

        User fakeUser = new User();
        fakeUser.setId(1L);

        Patient fakePatient = new Patient();
        
        AvailabilitySlot fakeSlot = new AvailabilitySlot();
        fakeSlot.setIsBooked(true); //WE ARE FAKING AN ALREADY BOOKED SLOT

        // Program the Mocks to return our fake data when asked
        when(userRepository.findByEmail("test@patient.com")).thenReturn(Optional.of(fakeUser));
        when(patientRepository.findByUserId(1L)).thenReturn(Optional.of(fakePatient));
        when(slotRepository.findById(99L)).thenReturn(Optional.of(fakeSlot));

        //ACT & ASSERT: Verify that the code crashes with our custom exception
        SlotUnavailableException thrownException = assertThrows(
                SlotUnavailableException.class, 
                () -> schedulingService.bookAppointment(request, "test@patient.com")
        );

        // Verify the error message is correct
        assertEquals("Sorry, this slot has already been booked.", thrownException.getMessage());

        // Verify that the system NEVER tried to save a double-booked appointment
        //We specify the exact class Mockito should look for
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }
}
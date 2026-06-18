package com.smartclinic.api.events;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
public class AppointmentBookedEvent extends ApplicationEvent {
    
    private final String patientEmail;
    private final String doctorName;
    private final LocalDate appointmentDate;
    private final LocalTime appointmentTime;

    // The Constructor maps the data when the event is created
    public AppointmentBookedEvent(Object source, String patientEmail, String doctorName, LocalDate appointmentDate, LocalTime appointmentTime) {
        super(source);
        this.patientEmail = patientEmail;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }
}
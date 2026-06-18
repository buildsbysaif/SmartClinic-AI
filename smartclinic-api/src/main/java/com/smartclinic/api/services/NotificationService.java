package com.smartclinic.api.services;

import com.smartclinic.api.events.AppointmentBookedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    @Async // FORCES THIS METHOD TO RUN ON A SEPARATE BACKGROUND THREAD
    @EventListener // TELLS SPRING THIS METHOD IS LISTENING FOR THE EVENT
    public void handleAppointmentBookedEvent(AppointmentBookedEvent event) {
        try {
            //Simulate the network latency of connecting to an external SMTP server
            log.info("BACKGROUND THREAD STARTED: Preparing to send email notifications...");
            Thread.sleep(3000); // Forces the background thread to pause for 3 seconds

            //Execute the notification logic
            String emailBody = String.format(
                "Dear Patient (%s), your appointment with %s on %s at %s has been confirmed.",
                event.getPatientEmail(), 
                event.getDoctorName(), 
                event.getAppointmentDate(), 
                event.getAppointmentTime()
            );

            log.info("📧 EMAIL SUCCESSFULLY SENT TO: {}", event.getPatientEmail());
            log.info("📝 EMAIL CONTENTS: {}", emailBody);
            log.info("📱 SMS SUCCESSFULLY SENT TO DOCTOR: {}", event.getDoctorName());

        } catch (InterruptedException e) {
            log.error("Failed to send notification email", e);
            Thread.currentThread().interrupt();
        }
    }
}
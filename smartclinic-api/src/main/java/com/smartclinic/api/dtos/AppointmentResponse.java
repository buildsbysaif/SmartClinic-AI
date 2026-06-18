package com.smartclinic.api.dtos;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class AppointmentResponse {
    private Long appointmentId;
    private String doctorName;
    private LocalDate appointmentDate;
    private LocalTime startTime;
    private String status;
}
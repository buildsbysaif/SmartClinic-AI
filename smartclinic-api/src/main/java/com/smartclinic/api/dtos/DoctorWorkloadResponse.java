package com.smartclinic.api.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DoctorWorkloadResponse {
    private String doctorName;
    private long totalAppointmentsToday;
    private long totalAppointmentsThisWeek;
    private long completedAppointments;
    private long pendingAppointments;
    private String utilizationInsight; 
}
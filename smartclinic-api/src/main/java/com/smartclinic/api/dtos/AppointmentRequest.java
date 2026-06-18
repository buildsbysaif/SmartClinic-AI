package com.smartclinic.api.dtos;

import lombok.Data;

@Data
public class AppointmentRequest {
    private Long slotId;
    private String symptoms;
    private String aiSuggestedPriority; 
}
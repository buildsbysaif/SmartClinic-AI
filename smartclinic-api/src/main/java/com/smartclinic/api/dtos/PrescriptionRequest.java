package com.smartclinic.api.dtos;

import lombok.Data;

@Data
public class PrescriptionRequest {
    private String medicationName;
    private String dosage;
    private String frequency; 
}
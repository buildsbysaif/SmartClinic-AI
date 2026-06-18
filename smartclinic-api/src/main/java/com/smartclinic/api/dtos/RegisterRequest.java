package com.smartclinic.api.dtos;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String role; // "ROLE_PATIENT", "ROLE_DOCTOR", etc.
}
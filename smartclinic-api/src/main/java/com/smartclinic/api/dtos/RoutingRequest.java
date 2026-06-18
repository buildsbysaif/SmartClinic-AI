package com.smartclinic.api.dtos;

import lombok.Data;

@Data
public class RoutingRequest {
    private String symptoms; // e.g., "I have severe chest pain and cannot breathe"
}
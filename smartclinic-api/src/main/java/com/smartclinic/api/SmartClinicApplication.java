package com.smartclinic.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync; 

@SpringBootApplication
@EnableAsync // TELLS SPRING TO ALLOW BACKGROUND THREADS
public class SmartClinicApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartClinicApplication.class, args);
        
        System.out.println("\n=================================================");
        System.out.println("🚀 SMARTCLINIC AI BACKEND STARTED SUCCESSFULLY 🚀");
        System.out.println("=================================================\n");
    }

}
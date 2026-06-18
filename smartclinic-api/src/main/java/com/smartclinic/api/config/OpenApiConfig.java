package com.smartclinic.api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "SmartClinic AI API",
                version = "1.0",
                description = "Enterprise Healthcare Routing, Scheduling, and AI Summary System",
                contact = @Contact(
                        name = "Backend Architecture Team",
                        email = "support@smartclinic.com"
                )
        ),
        security = {
                @SecurityRequirement(name = "bearerAuth") // Forces all endpoints to expect the token
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT authentication. Paste your token here (without the 'Bearer ' prefix).",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}
package com.mvp.olderya.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "OlderYa API",
        version = "1.0",
        description = "API documentation for the OlderYa application - Caregiver Management System",
        contact = @Contact(
            name = "Support Team",
            email = "support@olderya.com",
            url = "https://olderya.com"
        ),
        license = @License(
            name = "Apache 2.0",
            url = "http://www.apache.org/licenses/LICENSE-2.0"
        )
    )
)
public class OpenApiConfig {
}

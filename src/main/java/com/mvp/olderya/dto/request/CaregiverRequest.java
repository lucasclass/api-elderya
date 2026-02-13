package com.mvp.olderya.dto.request;
 
 import jakarta.validation.constraints.Email;
 import jakarta.validation.constraints.NotBlank;
 import lombok.Data;
 import java.math.BigDecimal;
 
 
 @Data
 public class CaregiverRequest {
     @NotBlank
     @io.swagger.v3.oas.annotations.media.Schema(description = "Full name of the caregiver", example = "Maria Silva")
     private String name;
 
     @Email
     @NotBlank
     @io.swagger.v3.oas.annotations.media.Schema(description = "Email address", example = "maria.silva@example.com")
     private String email;
 
     @NotBlank
     @io.swagger.v3.oas.annotations.media.Schema(description = "Password for the account", example = "SecurePass123!", accessMode = io.swagger.v3.oas.annotations.media.Schema.AccessMode.WRITE_ONLY)
     private String password;
 
     @io.swagger.v3.oas.annotations.media.Schema(description = "Specialization or area of expertise", example = "Geriatrics")
     private String specialization;
     @io.swagger.v3.oas.annotations.media.Schema(description = "Hourly rate in local currency", example = "50.00")
     private BigDecimal hourlyRate;
 }

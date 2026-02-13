package com.mvp.olderya.dto.response;
 
 import lombok.Data;
 import java.math.BigDecimal;
 
 @Data
 public class CaregiverResponse {
    @io.swagger.v3.oas.annotations.media.Schema(description = "Unique identifier of the caregiver", example = "1")
    private Long id;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Full name of the caregiver", example = "Maria Silva")
    private String name;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Email address", example = "maria.silva@example.com")
    private String email;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Specialization", example = "Geriatrics")
    private String specialization;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Hourly rate", example = "50.00")
    private BigDecimal hourlyRate;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Availability status", example = "true")
    private boolean available;
 }

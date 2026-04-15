package com.mvp.olderya.dto.request;
 
 import jakarta.validation.constraints.Email;
 import jakarta.validation.constraints.NotBlank;
 import lombok.Data;
 import java.math.BigDecimal;
 
 
 @Data
 public class CaregiverRequest {
     @NotBlank
     @io.swagger.v3.oas.annotations.media.Schema(description = "Nome completo do cuidador", example = "Maria Silva")
     private String name;
 
     @Email
     @NotBlank
     @io.swagger.v3.oas.annotations.media.Schema(description = "Endereço de email", example = "maria.silva@example.com")
     private String email;
 
     @NotBlank
     @io.swagger.v3.oas.annotations.media.Schema(description = "Senha para a conta", example = "SecurePass123!", accessMode = io.swagger.v3.oas.annotations.media.Schema.AccessMode.WRITE_ONLY)
     private String password;
 
     @io.swagger.v3.oas.annotations.media.Schema(description = "Especialização", example = "Geriatrics")
     private String specialization;
     @io.swagger.v3.oas.annotations.media.Schema(description = "Taxa por hora", example = "50.00")
     private BigDecimal hourlyRate;
 }

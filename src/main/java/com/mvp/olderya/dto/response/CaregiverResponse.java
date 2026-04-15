package com.mvp.olderya.dto.response;
 
 import lombok.Data;
 import java.math.BigDecimal;
 
 @Data
 public class CaregiverResponse {
    @io.swagger.v3.oas.annotations.media.Schema(description = "Id únido de cada cuidador", example = "1")
    private Long id;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Nome completo do cuidador", example = "Maria Silva")
    private String name;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Endereço de email", example = "maria.silva@example.com")
    private String email;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Especialização", example = "Geriatrics")
    private String specialization;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Taxa por hora", example = "50.00")
    private BigDecimal hourlyRate;
    @io.swagger.v3.oas.annotations.media.Schema(description = "Disponibilidade", example = "true")
    private boolean available;
 }

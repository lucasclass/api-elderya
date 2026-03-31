package com.mvp.olderya.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClientRequest {
    @NotBlank
    @io.swagger.v3.oas.annotations.media.Schema(description = "Nome completo do cliente", example = "João Souza")
    private String name;

    @Email
    @NotBlank
    @io.swagger.v3.oas.annotations.media.Schema(description = "Endereço de email", example = "joao.souza@example.com")
    private String email;

    @NotBlank
    @io.swagger.v3.oas.annotations.media.Schema(description = "Senha para a conta", example = "SecurePass123!", accessMode = io.swagger.v3.oas.annotations.media.Schema.AccessMode.WRITE_ONLY)
    private String password;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Telefone de contato", example = "+55 11 99999-9999")
    private String phone;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Endereço", example = "Rua das Flores, 123 - São Paulo, SP")
    private String address;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Necessidades de cuidado específicas", example = "Dificuldade de locomoção, precisa de ajuda para banho e medicação.")
    private String careNeeds;
}

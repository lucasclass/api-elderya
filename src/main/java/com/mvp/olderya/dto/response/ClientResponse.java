package com.mvp.olderya.dto.response;

import lombok.Data;

@Data
public class ClientResponse {

    @io.swagger.v3.oas.annotations.media.Schema(description = "ID do cliente", example = "1")
    private Long id;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Nome completo", example = "João Souza")
    private String name;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Endereço de email", example = "joao.souza@example.com")
    private String email;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Telefone de contato", example = "+55 11 99999-9999")
    private String phone;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Endereço", example = "Rua das Flores, 123")
    private String address;

    @io.swagger.v3.oas.annotations.media.Schema(description = "Necessidades de cuidado", example = "Dificuldade de locomoção")
    private String careNeeds;
}

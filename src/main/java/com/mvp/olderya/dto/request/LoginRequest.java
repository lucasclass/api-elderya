package com.mvp.olderya.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "Payload for user login")
public class LoginRequest {

    @Email
    @NotBlank
    @Schema(description = "User email address", example = "joao.silva@email.com")
    private String email;

    @NotBlank
    @Schema(description = "User password", example = "senha123")
    private String password;
}

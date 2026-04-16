package com.mvp.olderya.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "Payload for creating a new user account")
public class UserRequest {

    @NotBlank
    @Schema(description = "User's full name", example = "João Silva")
    private String name;

    @Email
    @NotBlank
    @Schema(description = "User email address (must be unique)", example = "joao.silva@email.com")
    private String email;

    @NotBlank
    @Schema(description = "User password (min 6 characters)", example = "senha123")
    private String password;

    @Schema(description = "User role in the system", example = "USER", allowableValues = {"USER", "ADMIN", "CAREGIVER"})
    private String role;
}

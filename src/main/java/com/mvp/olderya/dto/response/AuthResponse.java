package com.mvp.olderya.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Response returned after authentication")
public class AuthResponse {

    @Schema(description = "Status message", example = "Login successful")
    private String message;

    @Schema(description = "Whether the user exists and credentials are valid", example = "true")
    private boolean authenticated;

    @Schema(description = "User role", example = "USER")
    private String role;

    @Schema(description = "User's full name", example = "João Silva")
    private String name;

    @Schema(description = "User's email address", example = "joao.silva@email.com")
    private String email;
}

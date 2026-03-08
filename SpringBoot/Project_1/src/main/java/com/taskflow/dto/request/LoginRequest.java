package com.taskflow.dto.request;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                       LOGIN REQUEST DTO                                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ DTO for user login credentials.                                               ║
 * ║                                                                               ║
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields:                                                                       ║
 * ║ - username: @NotBlank                                                         ║
 * ║ - password: @NotBlank                                                         ║
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor                    ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class LoginRequest {
    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;
}
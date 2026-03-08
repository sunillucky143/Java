package com.taskflow.dto.response;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                     AUTH RESPONSE DTO                                         ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ Response sent after successful authentication.                                ║
 * ║                                                                               ║
 * ║ Contains JWT token that client must include in subsequent requests:           ║
 * ║ Authorization: Bearer <token>                                                 ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields:                                                                       ║
 * ║ - token: String (the JWT token)                                               ║
 * ║ - type: String (default "Bearer")                                             ║
 * ║ - username: String                                                            ║
 * ║ - email: String                                                               ║
 * ║ - role: String                                                                ║
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @Builder, @AllArgsConstructor, @NoArgsConstructor          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private String username;
    private String email;
    private String role;
}

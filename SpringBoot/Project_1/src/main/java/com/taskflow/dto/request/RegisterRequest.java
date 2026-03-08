package com.taskflow.dto.request;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    REGISTER REQUEST DTO                                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: DTO (Data Transfer Object)                                           ║
 * ║                                                                               ║
 * ║ DTOs are objects that carry data between layers/systems.                      ║
 * ║                                                                               ║
 * ║ WHY USE DTOs instead of Entities?                                             ║
 * ║                                                                               ║
 * ║ 1. SECURITY:                                                                  ║
 * ║    - Don't expose internal entity structure                                   ║
 * ║    - Control what fields are accepted/returned                                ║
 * ║    - Prevent over-posting attacks (user can't set "role" to ADMIN)            ║
 * ║                                                                               ║
 * ║ 2. FLEXIBILITY:                                                               ║
 * ║    - API can differ from database schema                                      ║
 * ║    - Combine data from multiple entities                                      ║
 * ║    - Version your API independently                                           ║
 * ║                                                                               ║
 * ║ 3. VALIDATION:                                                                ║
 * ║    - Apply validation rules specific to the operation                         ║
 * ║    - Different validations for create vs update                               ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Bean Validation Annotations                                          ║
 * ║                                                                               ║
 * ║ @NotNull     - Field must not be null                                         ║
 * ║ @NotEmpty    - String/Collection must not be null or empty                    ║
 * ║ @NotBlank    - String must not be null, empty, or whitespace only             ║
 * ║ @Size(min, max) - String/Collection size constraints                          ║
 * ║ @Email       - Must be valid email format                                     ║
 * ║ @Min/@Max    - Numeric value constraints                                      ║
 * ║ @Pattern     - Must match regex pattern                                       ║
 * ║ @Past/@Future - Date constraints                                              ║
 * ║                                                                               ║
 * ║ These validations are triggered when you use @Valid in controller:            ║
 * ║ public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req)    ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Fields with validations:                                                      ║
 * ║ - username: @NotBlank, @Size(min = 3, max = 50)                               ║
 * ║ - email: @NotBlank, @Email                                                    ║
 * ║ - password: @NotBlank, @Size(min = 6, message = "Password must be >= 6 chars")
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor                    ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Add imports
// import jakarta.validation.constraints.*;
// import lombok.*;
import jakarta.validation.constraints.*;
import lombok.*;

// TODO: Add annotations and create class


// @Data
// @NoArgsConstructor
// @AllArgsConstructor

@Data
@NoArgsConstructor
@AllArgsConstructor

// public class RegisterRequest {
//
//     @NotBlank(message = "Username is required")
//     @Size(min = 3, max = 50, message = "Username must be 3-50 characters")
//     private String username;
//
//     // TODO: Add email field with validations
//
//     // TODO: Add password field with validations
//
// }

public class RegisterRequest {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be 3-50 characters")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
}
package com.taskflow.entity;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                              ROLE ENUM                                        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Enums for Fixed Set of Values                                        ║
 * ║                                                                               ║
 * ║ Use enums when you have a fixed, known set of values.                         ║
 * ║ Benefits:                                                                     ║
 * ║ - Type safety (can't assign invalid values)                                   ║
 * ║ - IDE autocomplete                                                            ║
 * ║ - Easy to use in switch statements                                            ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ SPRING SECURITY NOTE:                                                         ║
 * ║                                                                               ║
 * ║ Spring Security expects roles prefixed with "ROLE_"                           ║
 * ║ Example: ROLE_USER, ROLE_ADMIN                                                ║
 * ║                                                                               ║
 * ║ When using @PreAuthorize("hasRole('ADMIN')"), Spring automatically            ║
 * ║ adds "ROLE_" prefix, so it checks for "ROLE_ADMIN"                            ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Create enum with values:                                                      ║
 * ║ - ROLE_USER  (regular user)                                                   ║
 * ║ - ROLE_ADMIN (administrator with full access)                                 ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Create the Role enum with ROLE_USER and ROLE_ADMIN values

public enum Role {
    ROLE_USER,
    ROLE_ADMIN
}

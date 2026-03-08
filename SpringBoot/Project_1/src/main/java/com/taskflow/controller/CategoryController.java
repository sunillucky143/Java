package com.taskflow.controller;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                       CATEGORY CONTROLLER                                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ REST API for managing task categories.                                        ║
 * ║                                                                               ║
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Endpoints:                                                                    ║
 * ║ - GET    /api/categories       → Get all categories                           ║
 * ║ - GET    /api/categories/{id}  → Get category by ID                           ║
 * ║ - POST   /api/categories       → Create category (ADMIN only)                 ║
 * ║ - PUT    /api/categories/{id}  → Update category (ADMIN only)                 ║
 * ║ - DELETE /api/categories/{id}  → Delete category (ADMIN only)                 ║
 * ║                                                                               ║
 * ║ CONCEPT: Method-Level Security                                                ║
 * ║                                                                               ║
 * ║ @PreAuthorize("hasRole('ADMIN')")                                             ║
 * ║ public ResponseEntity<?> createCategory(...) { }                              ║
 * ║                                                                               ║
 * ║ This checks user role BEFORE method execution.                                ║
 * ║ Requires @EnableMethodSecurity in SecurityConfig.                             ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement

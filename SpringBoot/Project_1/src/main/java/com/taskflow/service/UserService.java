package com.taskflow.service;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                           USER SERVICE                                        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Service Layer                                                        ║
 * ║                                                                               ║
 * ║ The Service layer contains BUSINESS LOGIC.                                    ║
 * ║                                                                               ║
 * ║ LAYER RESPONSIBILITIES:                                                       ║
 * ║ Controller → Handles HTTP, validation, calls service                          ║
 * ║ Service    → Business logic, transactions, orchestration                      ║
 * ║ Repository → Data access only                                                 ║
 * ║                                                                               ║
 * ║ WHY separate Service from Controller?                                         ║
 * ║ - Reusability: Same logic used by REST API, scheduled jobs, CLI               ║
 * ║ - Testability: Easy to unit test without HTTP concerns                        ║
 * ║ - Transactions: @Transactional works best at service level                    ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: @Service Annotation                                                  ║
 * ║                                                                               ║
 * ║ - Marks this class as a Spring service bean                                   ║
 * ║ - Specialization of @Component                                                ║
 * ║ - Semantically indicates "this is business logic"                             ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Dependency Injection                                                 ║
 * ║                                                                               ║
 * ║ Instead of creating dependencies with "new":                                  ║
 * ║   private UserRepository userRepo = new UserRepositoryImpl(); // BAD          ║
 * ║                                                                               ║
 * ║ Let Spring inject them:                                                       ║
 * ║   @RequiredArgsConstructor  // Lombok generates constructor                   ║
 * ║   public class UserService {                                                  ║
 * ║       private final UserRepository userRepository;  // Injected by Spring     ║
 * ║   }                                                                           ║
 * ║                                                                               ║
 * ║ Benefits:                                                                     ║
 * ║ - Loose coupling (depends on interface, not implementation)                   ║
 * ║ - Easy testing (can inject mocks)                                             ║
 * ║ - Spring manages lifecycle                                                    ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: @Transactional                                                       ║
 * ║                                                                               ║
 * ║ @Transactional                                                                ║
 * ║ public User createUser(RegisterRequest request) {                             ║
 * ║     // All database operations in this method are in ONE transaction          ║
 * ║     // If any operation fails, ALL changes are rolled back                    ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ║ Can be applied at class level (all methods) or method level.                  ║
 * ║ Use @Transactional(readOnly = true) for read operations (performance boost).  ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ 1. Add @Service annotation                                                    ║
 * ║ 2. Add @RequiredArgsConstructor (Lombok)                                      ║
 * ║ 3. Inject dependencies:                                                       ║
 * ║    - UserRepository                                                           ║
 * ║    - PasswordEncoder (for hashing passwords)                                  ║
 * ║                                                                               ║
 * ║ 4. Implement methods:                                                         ║
 * ║                                                                               ║
 * ║    @Transactional                                                             ║
 * ║    public User registerUser(RegisterRequest request) {                        ║
 * ║        // 1. Check if username/email already exists                           ║
 * ║        // 2. Create User entity from request                                  ║
 * ║        // 3. Hash password with passwordEncoder.encode()                      ║
 * ║        // 4. Set default role (ROLE_USER)                                     ║
 * ║        // 5. Save and return                                                  ║
 * ║    }                                                                          ║
 * ║                                                                               ║
 * ║    @Transactional(readOnly = true)                                            ║
 * ║    public User findByUsername(String username) { ... }                        ║
 * ║                                                                               ║
 * ║    @Transactional(readOnly = true)                                            ║
 * ║    public User findById(Long id) { ... }                                      ║
 * ║                                                                               ║
 * ║ NOTE: Throw custom exceptions when user not found (we'll create these)        ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Add imports and implement

// @Service
// @RequiredArgsConstructor
// public class UserService {
//
//     private final UserRepository userRepository;
//     private final PasswordEncoder passwordEncoder;
//
//     // TODO: Implement methods
//
// }

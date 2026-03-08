package com.taskflow.controller;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                        AUTH CONTROLLER                                        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: REST Controller                                                      ║
 * ║                                                                               ║
 * ║ @RestController = @Controller + @ResponseBody                                 ║
 * ║ - @Controller: Marks class as Spring MVC controller                           ║
 * ║ - @ResponseBody: Return values are serialized to JSON (not view names)        ║
 * ║                                                                               ║
 * ║ @RequestMapping("/api/auth")                                                  ║
 * ║ - Base path for all endpoints in this controller                              ║
 * ║ - Full paths: /api/auth/register, /api/auth/login                             ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: HTTP Method Annotations                                              ║
 * ║                                                                               ║
 * ║ @GetMapping     → GET request (read data)                                     ║
 * ║ @PostMapping    → POST request (create data)                                  ║
 * ║ @PutMapping     → PUT request (update entire resource)                        ║
 * ║ @PatchMapping   → PATCH request (partial update)                              ║
 * ║ @DeleteMapping  → DELETE request (delete data)                                ║
 * ║                                                                               ║
 * ║ Example:                                                                      ║
 * ║ @PostMapping("/register")                                                     ║
 * ║ public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest r)  ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: @RequestBody and @Valid                                              ║
 * ║                                                                               ║
 * ║ @RequestBody                                                                  ║
 * ║ - Deserializes JSON request body to Java object                               ║
 * ║ - Uses Jackson library under the hood                                         ║
 * ║                                                                               ║
 * ║ @Valid                                                                        ║
 * ║ - Triggers validation on the request object                                   ║
 * ║ - If validation fails, throws MethodArgumentNotValidException                 ║
 * ║ - Our GlobalExceptionHandler catches this                                     ║
 * ║                                                                               ║
 * ║ Example:                                                                      ║
 * ║ public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req)    ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: ResponseEntity                                                       ║
 * ║                                                                               ║
 * ║ Represents full HTTP response: status + headers + body                        ║
 * ║                                                                               ║
 * ║ ResponseEntity.ok(body)              → 200 OK                                 ║
 * ║ ResponseEntity.created(uri).body(b)  → 201 Created                            ║
 * ║ ResponseEntity.badRequest().body(b)  → 400 Bad Request                        ║
 * ║ ResponseEntity.notFound().build()    → 404 Not Found                          ║
 * ║ ResponseEntity.status(HttpStatus.CREATED).body(body)                          ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ @RestController                                                               ║
 * ║ @RequestMapping("/api/auth")                                                  ║
 * ║ @RequiredArgsConstructor                                                      ║
 * ║ public class AuthController {                                                 ║
 * ║                                                                               ║
 * ║     private final AuthService authService;                                    ║
 * ║                                                                               ║
 * ║     @PostMapping("/register")                                                 ║
 * ║     public ResponseEntity<ApiResponse<AuthResponse>> register(                ║
 * ║             @Valid @RequestBody RegisterRequest request) {                    ║
 * ║         AuthResponse response = authService.register(request);                ║
 * ║         return ResponseEntity                                                 ║
 * ║             .status(HttpStatus.CREATED)                                       ║
 * ║             .body(ApiResponse.success("User registered successfully", response));
 * ║     }                                                                         ║
 * ║                                                                               ║
 * ║     @PostMapping("/login")                                                    ║
 * ║     public ResponseEntity<ApiResponse<AuthResponse>> login(                   ║
 * ║             @Valid @RequestBody LoginRequest request) {                       ║
 * ║         AuthResponse response = authService.login(request);                   ║
 * ║         return ResponseEntity.ok(ApiResponse.success("Login successful", response));
 * ║     }                                                                         ║
 * ║ }                                                                             ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement

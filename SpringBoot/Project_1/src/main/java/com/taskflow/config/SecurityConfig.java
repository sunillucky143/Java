package com.taskflow.config;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                       SECURITY CONFIGURATION                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Spring Security Configuration                                        ║
 * ║                                                                               ║
 * ║ This class configures HOW Spring Security protects your application.          ║
 * ║                                                                               ║
 * ║ @Configuration - Marks this as a configuration class                          ║
 * ║ @EnableWebSecurity - Enables Spring Security's web security                   ║
 * ║ @EnableMethodSecurity - Enables @PreAuthorize, @Secured annotations           ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: SecurityFilterChain (Spring Security 6+)                             ║
 * ║                                                                               ║
 * ║ In older versions: extend WebSecurityConfigurerAdapter                        ║
 * ║ In Spring Security 6+: Define a SecurityFilterChain @Bean                     ║
 * ║                                                                               ║
 * ║ @Bean                                                                         ║
 * ║ public SecurityFilterChain filterChain(HttpSecurity http) {                   ║
 * ║     return http                                                               ║
 * ║         .csrf(...)       // CSRF protection config                            ║
 * ║         .authorizeHttpRequests(...)  // URL authorization rules               ║
 * ║         .sessionManagement(...)      // Session config                        ║
 * ║         .build();                                                             ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: CSRF (Cross-Site Request Forgery)                                    ║
 * ║                                                                               ║
 * ║ CSRF attacks trick users into making requests they didn't intend.             ║
 * ║                                                                               ║
 * ║ For REST APIs with JWT:                                                       ║
 * ║ - CSRF protection is typically DISABLED                                       ║
 * ║ - JWT tokens are sent in Authorization header, not cookies                    ║
 * ║ - Attackers can't forge the Authorization header                              ║
 * ║                                                                               ║
 * ║ .csrf(csrf -> csrf.disable())                                                 ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Authorization Rules                                                  ║
 * ║                                                                               ║
 * ║ .authorizeHttpRequests(auth -> auth                                           ║
 * ║     .requestMatchers("/api/auth/**").permitAll()    // Public endpoints       ║
 * ║     .requestMatchers("/api/admin/**").hasRole("ADMIN") // Admin only          ║
 * ║     .anyRequest().authenticated()                    // All else need auth    ║
 * ║ )                                                                             ║
 * ║                                                                               ║
 * ║ Methods:                                                                      ║
 * ║ - permitAll() - No authentication needed                                      ║
 * ║ - authenticated() - Any authenticated user                                    ║
 * ║ - hasRole("ADMIN") - User must have ROLE_ADMIN                                ║
 * ║ - hasAuthority("ROLE_ADMIN") - Exact authority match                          ║
 * ║ - hasAnyRole("USER", "ADMIN") - Any of these roles                            ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Session Management                                                   ║
 * ║                                                                               ║
 * ║ .sessionManagement(session -> session                                         ║
 * ║     .sessionCreationPolicy(SessionCreationPolicy.STATELESS)                   ║
 * ║ )                                                                             ║
 * ║                                                                               ║
 * ║ STATELESS - No session created (we use JWT)                                   ║
 * ║ ALWAYS - Always create session                                                ║
 * ║ IF_REQUIRED - Create only if needed                                           ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ @Configuration                                                                ║
 * ║ @EnableWebSecurity                                                            ║
 * ║ @EnableMethodSecurity                                                         ║
 * ║ @RequiredArgsConstructor                                                      ║
 * ║ public class SecurityConfig {                                                 ║
 * ║                                                                               ║
 * ║     private final JwtAuthenticationFilter jwtAuthFilter;                      ║
 * ║     private final CustomUserDetailsService userDetailsService;                ║
 * ║                                                                               ║
 * ║     @Bean                                                                     ║
 * ║     public SecurityFilterChain securityFilterChain(HttpSecurity http)         ║
 * ║             throws Exception {                                                ║
 * ║         return http                                                           ║
 * ║             .csrf(csrf -> csrf.disable())                                     ║
 * ║             .authorizeHttpRequests(auth -> auth                               ║
 * ║                 .requestMatchers("/api/auth/**").permitAll()                  ║
 * ║                 .requestMatchers("/h2-console/**").permitAll()                ║
 * ║                 .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
 * ║                 .anyRequest().authenticated()                                 ║
 * ║             )                                                                 ║
 * ║             .sessionManagement(session -> session                             ║
 * ║                 .sessionCreationPolicy(SessionCreationPolicy.STATELESS)       ║
 * ║             )                                                                 ║
 * ║             .authenticationProvider(authenticationProvider())                 ║
 * ║             .addFilterBefore(jwtAuthFilter,                                   ║
 * ║                 UsernamePasswordAuthenticationFilter.class)                   ║
 * ║             .headers(headers -> headers.frameOptions(f -> f.disable()))       ║
 * ║             .build();                                                         ║
 * ║     }                                                                         ║
 * ║                                                                               ║
 * ║     @Bean                                                                     ║
 * ║     public PasswordEncoder passwordEncoder() {                                ║
 * ║         return new BCryptPasswordEncoder();                                   ║
 * ║     }                                                                         ║
 * ║                                                                               ║
 * ║     @Bean                                                                     ║
 * ║     public AuthenticationProvider authenticationProvider() {                  ║
 * ║         DaoAuthenticationProvider provider = new DaoAuthenticationProvider(); ║
 * ║         provider.setUserDetailsService(userDetailsService);                   ║
 * ║         provider.setPasswordEncoder(passwordEncoder());                       ║
 * ║         return provider;                                                      ║
 * ║     }                                                                         ║
 * ║                                                                               ║
 * ║     @Bean                                                                     ║
 * ║     public AuthenticationManager authenticationManager(                       ║
 * ║             AuthenticationConfiguration config) throws Exception {            ║
 * ║         return config.getAuthenticationManager();                             ║
 * ║     }                                                                         ║
 * ║ }                                                                             ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement

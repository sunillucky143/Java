package com.taskflow.security;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                   CUSTOM USER DETAILS SERVICE                                 ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: UserDetailsService                                                   ║
 * ║                                                                               ║
 * ║ Spring Security's interface for loading user data.                            ║
 * ║ Called during authentication to get user details from YOUR database.          ║
 * ║                                                                               ║
 * ║ interface UserDetailsService {                                                ║
 * ║     UserDetails loadUserByUsername(String username)                           ║
 * ║         throws UsernameNotFoundException;                                     ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: UserDetails                                                          ║
 * ║                                                                               ║
 * ║ Spring Security's representation of a user.                                   ║
 * ║                                                                               ║
 * ║ interface UserDetails {                                                       ║
 * ║     String getUsername();                                                     ║
 * ║     String getPassword();                                                     ║
 * ║     Collection<? extends GrantedAuthority> getAuthorities();  // Roles        ║
 * ║     boolean isAccountNonExpired();                                            ║
 * ║     boolean isAccountNonLocked();                                             ║
 * ║     boolean isCredentialsNonExpired();                                        ║
 * ║     boolean isEnabled();                                                      ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ║ OPTIONS:                                                                      ║
 * ║ 1. Have your User entity implement UserDetails                                ║
 * ║ 2. Create a separate UserPrincipal class (wrapper)                            ║
 * ║ 3. Use Spring's User.builder() to create UserDetails                          ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: GrantedAuthority                                                     ║
 * ║                                                                               ║
 * ║ Represents a permission/role granted to user.                                 ║
 * ║ SimpleGrantedAuthority is the simple implementation.                          ║
 * ║                                                                               ║
 * ║ new SimpleGrantedAuthority("ROLE_USER")                                       ║
 * ║ new SimpleGrantedAuthority("ROLE_ADMIN")                                      ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ @Service                                                                      ║
 * ║ @RequiredArgsConstructor                                                      ║
 * ║ public class CustomUserDetailsService implements UserDetailsService {         ║
 * ║                                                                               ║
 * ║     private final UserRepository userRepository;                              ║
 * ║                                                                               ║
 * ║     @Override                                                                 ║
 * ║     public UserDetails loadUserByUsername(String username)                    ║
 * ║             throws UsernameNotFoundException {                                ║
 * ║                                                                               ║
 * ║         // 1. Find user in database                                           ║
 * ║         User user = userRepository.findByUsername(username)                   ║
 * ║             .orElseThrow(() -> new UsernameNotFoundException(                 ║
 * ║                 "User not found: " + username));                              ║
 * ║                                                                               ║
 * ║         // 2. Convert to UserDetails                                          ║
 * ║         // OPTION A: Using Spring's User builder                              ║
 * ║         return org.springframework.security.core.userdetails.User             ║
 * ║             .withUsername(user.getUsername())                                 ║
 * ║             .password(user.getPassword())                                     ║
 * ║             .authorities(new SimpleGrantedAuthority(user.getRole().name()))   ║
 * ║             .build();                                                         ║
 * ║                                                                               ║
 * ║         // OPTION B: If User implements UserDetails                           ║
 * ║         // return user;                                                       ║
 * ║     }                                                                         ║
 * ║ }                                                                             ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement

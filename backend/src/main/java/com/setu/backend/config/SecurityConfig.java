package com.setu.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Step 4 of docs/Build-Guide.md — the most important file in this repo.
 *
 * TODO (Backend Dev, Step 4):
 *   1. Inject your JwtAuthFilter (see security/) and add it before
 *      UsernamePasswordAuthenticationFilter.
 *   2. Configure which endpoints are public (/api/auth/login) vs
 *      protected (everything else).
 *   3. Once this compiles and a login endpoint issues a real JWT,
 *      move on to per-endpoint @PreAuthorize checks in each Controller.
 *
 * @EnableMethodSecurity is what makes @PreAuthorize("hasRole('HR')")
 * work on individual controller methods later.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Never store plain-text passwords — see docs/Security-Plan.md Section 1.1
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // safe here because we use stateless JWTs, not cookies
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .anyRequest().authenticated()
            );
        // TODO: .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
        return http.build();
    }
}

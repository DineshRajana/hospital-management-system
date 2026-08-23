package com.hms.pharmacyservice.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter) {

        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http

                // =========================================================
                // CSRF
                // =========================================================

                .csrf(csrf -> csrf.disable())

                // =========================================================
                // Stateless JWT Session
                // =========================================================

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                // =========================================================
                // Authorization Rules
                // =========================================================

                .authorizeHttpRequests(auth -> auth

                        // =================================================
                        // Swagger / OpenAPI
                        // =================================================

                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/webjars/**"
                        ).permitAll()

                        // =================================================
                        // Actuator
                        // =================================================

                        .requestMatchers(
                                "/actuator/health",
                                "/actuator/info"
                        ).permitAll()

                        // =================================================
                        // MEDICINES - GET
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/medicines/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "DOCTOR",
                                "USER",
                                "PHARMACIST"
                        )

                        // =================================================
                        // MEDICINES - POST
                        // =================================================

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/medicines/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST"
                        )

                        // =================================================
                        // MEDICINES - PUT
                        // =================================================

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/medicines/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST"
                        )

                        // =================================================
                        // MEDICINES - PATCH
                        // =================================================

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/medicines/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST"
                        )

                        // =================================================
                        // INVENTORY - GET
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/inventory/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST",
                                "DOCTOR"
                        )

                        // =================================================
                        // INVENTORY - POST
                        // =================================================

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/inventory/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST"
                        )

                        // =================================================
                        // INVENTORY - PUT
                        // =================================================

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/inventory/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST"
                        )

                        // =================================================
                        // INVENTORY - DELETE
                        // =================================================

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/inventory/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN"
                        )

                        // =================================================
                        // PRESCRIPTIONS - GET
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/prescriptions/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "DOCTOR",
                                "PHARMACIST",
                                "USER"
                        )

                        // =================================================
                        // PRESCRIPTIONS - CREATE
                        // =================================================

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/prescriptions"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "DOCTOR"
                        )

                        // =================================================
                        // PRESCRIPTIONS - CANCEL
                        // =================================================

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/prescriptions/*/cancel"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST"
                        )

                        // =================================================
                        // DISPENSING - GET
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/dispensing/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST",
                                "DOCTOR"
                        )

                        // =================================================
                        // DISPENSING - CREATE
                        // =================================================

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/dispensing"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN",
                                "PHARMACIST"
                        )

                        // =================================================
                        // EVERYTHING ELSE
                        // =================================================

                        .anyRequest()
                        .authenticated()
                )

                // =========================================================
                // JWT Authentication Filter
                // =========================================================

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
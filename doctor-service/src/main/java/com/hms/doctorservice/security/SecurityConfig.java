package com.hms.doctorservice.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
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

                // REST API - disable CSRF
                .csrf(csrf -> csrf.disable())

                // JWT authentication is stateless
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // ==============================
                        // Swagger / OpenAPI
                        // ==============================
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/webjars/**"
                        ).permitAll()

                        // ==============================
                        // GET - View doctors
                        // ==============================
                        .requestMatchers(
                                HttpMethod.GET,
                                "/doctors/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "USER",
                                "DOCTOR",
                                "SUPER_ADMIN"
                        )

                        // ==============================
                        // POST - Create doctor
                        // ==============================
                        .requestMatchers(
                                HttpMethod.POST,
                                "/doctors/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN"
                        )

                        // ==============================
                        // PUT - Update doctor
                        // ==============================
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/doctors/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN"
                        )

                        // ==============================
                        // DELETE - Delete doctor
                        // ==============================
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/doctors/**"
                        )
                        .hasAnyAuthority(
                                "ADMIN",
                                "SUPER_ADMIN"
                        )

                        // ==============================
                        // Everything else
                        // ==============================
                        .anyRequest()
                        .authenticated()
                )

                // ==============================
                // JWT Filter
                // ==============================
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
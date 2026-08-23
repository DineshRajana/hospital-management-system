package com.hms.patientservice.auth;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        System.out.println(
                "JWT Filter - "
                        + request.getMethod()
                        + " "
                        + request.getRequestURI()
        );

        if (authHeader == null) {

            System.out.println("JWT Filter - Authorization header is missing");

            filterChain.doFilter(request, response);
            return;
        }

        if (!authHeader.startsWith("Bearer ")) {

            System.out.println(
                    "JWT Filter - Invalid Authorization header"
            );

            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        System.out.println(
                "JWT Filter - Bearer token received. Length: "
                        + token.length()
        );

        if (!jwtService.isTokenValid(token)) {

            System.out.println(
                    "JWT Filter - Token is INVALID"
            );

            filterChain.doFilter(request, response);
            return;
        }

        String username = jwtService.extractUsername(token);

        System.out.println(
                "JWT Filter - Token is VALID. Username: "
                        + username
        );

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        List.of(
                                new SimpleGrantedAuthority("ROLE_USER")
                        )
                );

        authentication.setDetails(
                new WebAuthenticationDetailsSource()
                        .buildDetails(request)
        );

        SecurityContextHolder
                .getContext()
                .setAuthentication(authentication);

        System.out.println(
                "JWT Filter - Authentication set successfully"
        );

        filterChain.doFilter(request, response);
    }
}
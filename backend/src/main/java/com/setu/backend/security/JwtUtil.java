package com.setu.backend.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Step 4 of docs/Build-Guide.md.
 * Handles creating and validating JWTs. Keep this the ONLY place
 * in the codebase that touches JWT signing — every other class
 * should call into this one rather than handling tokens directly.
 */
@Component
public class JwtUtil {

    @Value("${setu.jwt.secret}")
    private String secret;

    @Value("${setu.jwt.expiration-ms}")
    private long expirationMs;

    private SecretKey key() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(String employeeId, String role) {
        return Jwts.builder()
                .subject(employeeId)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(key())
                .compact();
    }

    public String extractEmployeeId(String token) {
        return Jwts.parser().verifyWith(key()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }

    public String extractRole(String token) {
        return Jwts.parser().verifyWith(key()).build()
                .parseSignedClaims(token).getPayload().get("role", String.class);
    }

    public boolean isValid(String token) {
        try {
            Jwts.parser().verifyWith(key()).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false; // expired, tampered, or malformed — reject it
        }
    }
}

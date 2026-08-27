package com.quickcoders.auth_auto_project_modulo_9.dto;

public record LoginResponse(
        String token,
        long expiresAt
) {
}

package com.quickcoders.auth_auto_project_modulo_9.dto;

import com.quickcoders.auth_auto_project_modulo_9.entity.User;

import java.time.Instant;

/**
 * Nao expoe o campo senha. De proposito: o DTO de saida e a barreira que
 * impede o hash (ou pior, a senha em texto puro) de vazar pela API.
 */
public record UserResponse(
        Long id,
        String nome,
        String email,
        boolean ativo,
        Instant criadoEm
) {

    public static UserResponse de(User user) {
        return new UserResponse(
                user.getId(),
                user.getNome(),
                user.getEmail(),
                user.isAtivo(),
                user.getCriadoEm()
        );
    }
}

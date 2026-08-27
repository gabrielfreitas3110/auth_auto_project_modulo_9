package com.quickcoders.auth_auto_project_modulo_9.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest (

        @NotBlank(message = "Email é obrigatório") String email,
        @NotBlank(message = "Senha é obrigatória") String senha
) {

}

package com.quickcoders.auth_auto_project_modulo_9.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProdutoRequest(

        @NotBlank(message = "nome e obrigatorio")
        @Size(max = 120, message = "nome deve ter no maximo 120 caracteres")
        String nome,

        @Size(max = 500, message = "descricao deve ter no maximo 500 caracteres")
        String descricao,

        @NotNull(message = "preco e obrigatorio")
        @PositiveOrZero(message = "preco nao pode ser negativo")
        BigDecimal preco,

        @NotNull(message = "quantidade e obrigatoria")
        @PositiveOrZero(message = "quantidade nao pode ser negativa")
        Integer quantidade
) {
}

package com.financeiro.projeto.dto;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizarCategoria(
        @NotNull Long id,
        String nome
) {}
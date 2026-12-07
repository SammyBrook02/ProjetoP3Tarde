package com.financeiro.projeto.dto;

import com.financeiro.projeto.entities.TipoLancamento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroCategoria(
        @NotBlank String name,
        @NotNull TipoLancamento type
) {}



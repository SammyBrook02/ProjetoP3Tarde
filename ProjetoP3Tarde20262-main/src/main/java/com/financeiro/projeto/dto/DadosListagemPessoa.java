package com.financeiro.projeto.dto;

import com.financeiro.projeto.entities.Pessoa;

public record DadosListagemPessoa(
        Long id,
        String nome,
        DadosEndereco endereco
) {

    public DadosListagemPessoa(Pessoa pessoa) {
        this(
                pessoa.getId(),
                pessoa.getNome(),
                new DadosEndereco(pessoa.getEndereco())
        );
    }
}
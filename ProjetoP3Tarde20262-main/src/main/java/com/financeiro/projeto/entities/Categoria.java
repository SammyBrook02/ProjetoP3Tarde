package com.financeiro.projeto.entities;

import com.financeiro.projeto.dto.DadosAtualizarCategoria;
import com.financeiro.projeto.dto.DadosCadastroCategoria;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity(name = "Categoria")
@Table(name = "categorias")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;


    public Categoria(DadosCadastroCategoria dados) {
        this.name = dados.name();
    }


    public void atualizarInformacoes(DadosAtualizarCategoria dados) {
        if (dados.nome() != null) {
            this.name = dados.nome();
        }
    }

}
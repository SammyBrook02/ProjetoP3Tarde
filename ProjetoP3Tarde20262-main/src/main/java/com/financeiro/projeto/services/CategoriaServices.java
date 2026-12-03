package com.financeiro.projeto.services;


import com.financeiro.projeto.dto.DadosAtualizarCategoria;
import com.financeiro.projeto.dto.DadosCadastroCategoria;
import com.financeiro.projeto.dto.DadosDetalhamentoCategoria;
import com.financeiro.projeto.entities.Categoria;
import com.financeiro.projeto.repositorio.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaServices {

    @Autowired
    private CategoriaRepository repository;

@Transactional
    public Categoria cadastrar(DadosCadastroCategoria dados){
        return repository.save(new Categoria(dados));

    }

    public Page<DadosDetalhamentoCategoria> listarCategoria(Pageable paginacao) {
        return repository.findAll(paginacao).map(DadosDetalhamentoCategoria::new);
    }

    public Categoria detalharCategoria(Long id) {
        return repository.getReferenceById(id);
    }

    @Transactional
    public Categoria atualizarCategoria(DadosAtualizarCategoria dados) {
        var categoria = repository.getReferenceById(dados.id());
        categoria.atualizarInformacoes(dados);
        return categoria;
    }

    public void excluirCategoria(Long id) {
        repository.deleteById(id);
    }
}

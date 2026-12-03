package com.financeiro.projeto.controller;


import com.financeiro.projeto.dto.DadosAtualizarCategoria;
import com.financeiro.projeto.dto.DadosCadastroCategoria;
import com.financeiro.projeto.dto.DadosDetalhamentoCategoria;
import com.financeiro.projeto.dto.DadosDetalhamentoPessoa;
import com.financeiro.projeto.services.CategoriaServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("categorias")
public class CategoriaController {

    @Autowired
    public CategoriaServices services;

    @PostMapping
    public ResponseEntity<DadosDetalhamentoCategoria> cadastrar(
            @RequestBody @Valid DadosCadastroCategoria dados){

        var categoria = services.cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DadosDetalhamentoCategoria(categoria));


        }
        @GetMapping
        public ResponseEntity<Page<DadosDetalhamentoCategoria>> listar(@PageableDefault(
                size = 10, sort = {"nome"})Pageable paginacao){

         Page<DadosDetalhamentoCategoria> page = services.listarCategoria(paginacao);
         return ResponseEntity.ok(page);
        }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoCategoria> detalhar(@PathVariable Long id) {
        var categoria = services.detalharCategoria(id);
        return ResponseEntity.ok(new DadosDetalhamentoCategoria(categoria));
    }

    @PutMapping
    public ResponseEntity atualizar(@RequestBody @Valid DadosAtualizarCategoria dados){
        var categoria = services.atualizarCategoria(dados);
        return ResponseEntity.ok(new DadosDetalhamentoCategoria(categoria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        services.excluirCategoria(id);
        return ResponseEntity.noContent().build();
    }



    }


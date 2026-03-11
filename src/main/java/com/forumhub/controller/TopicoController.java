package com.forumhub.controller;

import com.forumhub.dto.DadosCadastroTopico;
import com.forumhub.dto.DadosListagemTopicos;
import com.forumhub.dto.DadosAtualizacaoTopico;
import com.forumhub.model.Topico;
import com.forumhub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Topico> criar(@RequestBody @Valid DadosCadastroTopico dados) {

        Topico topico = new Topico();

        topico.setTitulo(dados.titulo());
        topico.setMensagem(dados.mensagem());
        topico.setAutor(dados.autor());
        topico.setCurso(dados.curso());

        repository.save(topico);

        return ResponseEntity.ok(topico);
    }

    @GetMapping
    public ResponseEntity<List<DadosListagemTopicos>> listar() {

        List<DadosListagemTopicos> lista = repository
                .findAll()
                .stream()
                .map(DadosListagemTopicos::new)
                .toList();

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosListagemTopicos> detalhar(@PathVariable Long id) {

        Topico topico = repository.findById(id).orElse(null);

        if (topico == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new DadosListagemTopicos(topico));
    }

    @PutMapping
    public ResponseEntity<DadosListagemTopicos> atualizar(@RequestBody DadosAtualizacaoTopico dados) {

        Topico topico = repository.getReferenceById(dados.id());

        if (dados.titulo() != null) {
            topico.setTitulo(dados.titulo());
        }

        if (dados.mensagem() != null) {
            topico.setMensagem(dados.mensagem());
        }

        if (dados.curso() != null) {
            topico.setCurso(dados.curso());
        }

        return ResponseEntity.ok(new DadosListagemTopicos(topico));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
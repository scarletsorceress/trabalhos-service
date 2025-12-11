package com.tra.projeto.trabalhos_service.controller;

import java.util.Collection;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tra.projeto.trabalhos_service.dto.CriarTrabalhoRequest;
import com.tra.projeto.trabalhos_service.model.Trabalho;
import com.tra.projeto.trabalhos_service.repository.TrabalhoRepository;

@RestController
@RequestMapping("/trabalhos")
public class TrabalhoController {

    private final TrabalhoRepository repository;

    public TrabalhoController(TrabalhoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Trabalho> criar(@RequestBody CriarTrabalhoRequest request) {

        String id = UUID.randomUUID().toString();
        Trabalho novo = new Trabalho(id, request.nome());

        repository.save(novo);

        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @GetMapping
    public ResponseEntity<Collection<Trabalho>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trabalho> buscar(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

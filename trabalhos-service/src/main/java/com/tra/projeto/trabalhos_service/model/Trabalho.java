package com.tra.projeto.trabalhos_service.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Trabalho {

    @Id
    private String id;
    private String nome;

    @ElementCollection
    private List<String> arquivos = new ArrayList<>();

    public Trabalho() {}

    public Trabalho(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.arquivos = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setId(String id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }

    public List<String> getArquivos() { return arquivos; }

    public void addArquivo(String filename) {
        arquivos.add(filename);
    }
}

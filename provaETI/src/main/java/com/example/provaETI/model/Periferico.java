package com.example.provaETI.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity(name = "Periferico")
@Table(name = "Periferico")
public class Periferico {

    private Long id;
    private String nome;

    public Periferico(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

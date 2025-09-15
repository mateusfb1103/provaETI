package com.example.provaETI.model;

import jakarta.persistence.*;

@Entity(name = "Computador")
@Table(name = "Computador")
public class Computador {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome;
    private String cor;
    private Integer dataFabricacao;

    public Computador(Long id, String nome, String cor, Integer dataFabricacao) {
        this.id = id;
        this.nome = nome;
        this.cor = cor;
        this.dataFabricacao = dataFabricacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Integer getDataFabricacao() {
        return dataFabricacao;
    }

    public void setDataFabricacao(Integer dataFabricacao) {
        this.dataFabricacao = dataFabricacao;
    }
}

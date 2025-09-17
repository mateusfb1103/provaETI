package com.example.provaETI.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "Computador")
@Table(name = "Computador")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Computador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cor;
    private Integer dataFabricacao;

    @OneToMany(mappedBy = "computador", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Periferico> perifericos = new ArrayList<>();

    public void addPeriferico(Periferico periferico) {
        perifericos.add(periferico);
        periferico.setComputador(this);
    }

    public void removePeriferico(Periferico periferico) {
        perifericos.remove(periferico);
        periferico.setComputador(null);
    }
}
package com.example.provaETI.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Entity(name = "Periferico")
    @Table(name = "Periferico")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Periferico {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String nome;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "computador_id")
        @JsonIgnore
        private Computador computador;
    }
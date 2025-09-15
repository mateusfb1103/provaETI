package com.example.provaETI.service;

import com.example.provaETI.dto.ComputadorDTO;
import com.example.provaETI.model.Computador;
import com.example.provaETI.model.Periferico;
import com.example.provaETI.repository.ComputadorRepository;
import com.example.provaETI.repository.PerifericoRepository;

import java.util.Map;

public class ComputadorService {

    private ComputadorRepository computadorRepository;
    private PerifericoRepository perifericoRepository;

    public ComputadorService(ComputadorRepository computadorRepository, PerifericoRepository perifericoRepository) {
        this.computadorRepository = computadorRepository;
        this.perifericoRepository = perifericoRepository;
    }

    public Computador salvar(ComputadorDTO dto) {
        Computador computador = computadorRepository.findById(dto.getComputadorById())
                .orElseThrow(() -> new RuntimeException("Computador não encontrado"));
    }

}

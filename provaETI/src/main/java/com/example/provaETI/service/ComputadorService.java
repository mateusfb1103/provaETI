package com.example.provaETI.service;

import com.example.provaETI.dto.ComputadorDTO;
import com.example.provaETI.model.Computador;
import com.example.provaETI.repository.ComputadorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ComputadorService {

    @Autowired
    private ComputadorRepository computadorRepository;

    @Transactional(readOnly = true)
    public List<Computador> findAll() {
        return computadorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Computador findById(Long id) {
        return computadorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Computador não encontrado com o id: " + id));
    }

    @Transactional
    public Computador save(ComputadorDTO dto) {
        Computador computador = new Computador();
        computador.setNome(dto.getNome());
        computador.setCor(dto.getCor());
        computador.setDataFabricacao(dto.getDataFabricacao());
        return computadorRepository.save(computador);
    }

    @Transactional
    public Computador update(Long id, ComputadorDTO dto) {
        Computador computador = findById(id); // Reutiliza a busca e a exceção
        computador.setNome(dto.getNome());
        computador.setCor(dto.getCor());
        computador.setDataFabricacao(dto.getDataFabricacao());
        return computadorRepository.save(computador);
    }

    @Transactional
    public void delete(Long id) {
        if (!computadorRepository.existsById(id)) {
            throw new EntityNotFoundException("Computador não encontrado com o id: " + id);
        }
        computadorRepository.deleteById(id);
    }
}
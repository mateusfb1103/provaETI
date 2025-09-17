package com.example.provaETI.service;

import com.example.provaETI.dto.PerifericoDTO;
import com.example.provaETI.model.Computador;
import com.example.provaETI.model.Periferico;
import com.example.provaETI.repository.ComputadorRepository;
import com.example.provaETI.repository.PerifericoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class PerifericoService {

    @Autowired
    private PerifericoRepository perifericoRepository;

    @Autowired
    private ComputadorRepository computadorRepository;

    @Transactional(readOnly = true)
    public List<Periferico> findAll() {
        return perifericoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Periferico findById(Long id) {
        return perifericoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Periférico não encontrado com o id: " + id));
    }

    @Transactional
    public Periferico save(PerifericoDTO dto) {
        Computador computador = computadorRepository.findById(dto.getComputadorId())
                .orElseThrow(() -> new EntityNotFoundException("Computador não encontrado com o id: " + dto.getComputadorId()));

        Periferico periferico = new Periferico();
        periferico.setNome(dto.getNome());
        periferico.setComputador(computador);

        return perifericoRepository.save(periferico);
    }

    @Transactional
    public Periferico update(Long id, PerifericoDTO dto) {
        Periferico periferico = findById(id);
        periferico.setNome(dto.getNome());

        if (dto.getComputadorId() != null && !Objects.equals(periferico.getComputador().getId(), dto.getComputadorId())) {
            Computador novoComputador = computadorRepository.findById(dto.getComputadorId())
                    .orElseThrow(() -> new EntityNotFoundException("Novo computador não encontrado com o id: " + dto.getComputadorId()));
            periferico.setComputador(novoComputador);
        }

        return perifericoRepository.save(periferico);
    }

    @Transactional
    public void delete(Long id) {
        if (!perifericoRepository.existsById(id)) {
            throw new EntityNotFoundException("Periférico não encontrado com o id: " + id);
        }
        perifericoRepository.deleteById(id);
    }
}
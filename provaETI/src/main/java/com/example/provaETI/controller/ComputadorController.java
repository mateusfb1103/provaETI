package com.example.provaETI.controller;

import com.example.provaETI.dto.ComputadorDTO;
import com.example.provaETI.model.Computador;
import com.example.provaETI.service.ComputadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/computadores")
public class ComputadorController {

    @Autowired
    private ComputadorService service;

    @PostMapping
    public ResponseEntity<Computador> create(@RequestBody ComputadorDTO dto) {
        Computador novoComputador = service.save(dto);
        return new ResponseEntity<>(novoComputador, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Computador>> listAll() {
        List<Computador> computadores = service.findAll();
        return ResponseEntity.ok(computadores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Computador> findById(@PathVariable Long id) {
        Computador computador = service.findById(id);
        return ResponseEntity.ok(computador);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Computador> update(@PathVariable Long id, @RequestBody ComputadorDTO dto) {
        Computador computadorAtualizado = service.update(id, dto);
        return ResponseEntity.ok(computadorAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
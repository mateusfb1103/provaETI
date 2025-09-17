package com.example.provaETI.controller;

import com.example.provaETI.dto.PerifericoDTO;
import com.example.provaETI.model.Periferico;
import com.example.provaETI.service.PerifericoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perifericos")
public class PerifericoController {

    @Autowired
    private PerifericoService service;

    @PostMapping
    public ResponseEntity<Periferico> create(@RequestBody PerifericoDTO dto) {
        Periferico novoPeriferico = service.save(dto);
        return new ResponseEntity<>(novoPeriferico, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Periferico>> listAll() {
        List<Periferico> perifericos = service.findAll();
        return ResponseEntity.ok(perifericos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Periferico> findById(@PathVariable Long id) {
        Periferico periferico = service.findById(id);
        return ResponseEntity.ok(periferico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Periferico> update(@PathVariable Long id, @RequestBody PerifericoDTO dto) {
        Periferico perifericoAtualizado = service.update(id, dto);
        return ResponseEntity.ok(perifericoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
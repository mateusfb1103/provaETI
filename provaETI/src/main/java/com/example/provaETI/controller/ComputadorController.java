package com.example.provaETI.controller;

import com.example.provaETI.dto.ComputadorDTO;
import com.example.provaETI.model.Computador;
import com.example.provaETI.service.ComputadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/computador")
public class ComputadorController {

    @Autowired
    private ComputadorService service;

    public ComputadorController(ComputadorService service){
        this.service= service;
    }

    public ResponseEntity<Computador> criar(@RequestBody ComputadorDTO dto) {
        return ResponseEntity.ok(service.salvar(dto));
    }

}

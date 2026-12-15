package com.mru.proyecto.controllers;

import com.mru.proyecto.models.Enemigo;
import com.mru.proyecto.services.EnemigoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/enemigos")
public class EnemigoController {

    private final EnemigoService enemigoService;

    public EnemigoController(EnemigoService enemigoService) {
        this.enemigoService = enemigoService;
    }

    @GetMapping
    public List<Enemigo> listar() {
        return enemigoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enemigo> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.of(enemigoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Enemigo> crear(@RequestBody Enemigo enemigo) {
        return ResponseEntity.status(201).body(enemigoService.crear(enemigo));
    }
}

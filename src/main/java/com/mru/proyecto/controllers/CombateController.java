package com.mru.proyecto.controllers;

import com.mru.proyecto.models.Combate;
import com.mru.proyecto.services.CombateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/combates")
public class CombateController {

    private final CombateService combateService;

    public CombateController(CombateService combateService) {
        this.combateService = combateService;
    }
    
    @GetMapping
    public List<Combate> listar() {
        return combateService.listar();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Combate> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.of(combateService.buscarPorId(id));
    }
    
    @PostMapping
    public ResponseEntity<Combate> iniciar(@RequestBody Combate solicitud) {
        return ResponseEntity.status(201).body(combateService.iniciar(solicitud));
    }
    
    @PostMapping("/{id}/atacar")
    public Combate atacar(@PathVariable Integer id) {
        return combateService.atacar(id);
    }
}
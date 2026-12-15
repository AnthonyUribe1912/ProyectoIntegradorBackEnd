package com.mru.proyecto.controllers;

import com.mru.proyecto.models.Personaje;
import com.mru.proyecto.services.PersonajeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personajes")
public class PersonajeController {

    private final PersonajeService personajeService;

    public PersonajeController(PersonajeService personajeService) {
        this.personajeService = personajeService;
    }
    
    @GetMapping
    public List<Personaje> listar() {
        return personajeService.listar();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Personaje> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.of(personajeService.buscarPorId(id));
    }
    
    @PostMapping
    public ResponseEntity<Personaje> crear(@RequestBody Personaje personaje) {
        return ResponseEntity.status(201).body(personajeService.crear(personaje));
    }
}
package com.mru.proyecto.services;

import com.mru.proyecto.models.Personaje;
import com.mru.proyecto.repository.PersonajeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonajeService {

    private final PersonajeRepository personajeRepository;

    public PersonajeService(PersonajeRepository personajeRepository) {
        this.personajeRepository = personajeRepository;
    }

    public List<Personaje> listar() {
        return personajeRepository.findAll();
    }

    public Optional<Personaje> buscarPorId(Integer id) {
        return personajeRepository.findById(id);
    }

    public Personaje crear(Personaje personaje) {
        personaje.setId(null);
        return personajeRepository.save(personaje);
    }
}
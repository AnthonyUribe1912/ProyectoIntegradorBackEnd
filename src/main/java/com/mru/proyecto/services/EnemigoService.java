package com.mru.proyecto.services;

import com.mru.proyecto.models.Enemigo;
import com.mru.proyecto.repository.EnemigoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnemigoService {

    private final EnemigoRepository enemigoRepository;

    public EnemigoService(EnemigoRepository enemigoRepository) {
        this.enemigoRepository = enemigoRepository;
    }

    public List<Enemigo> listar() {
        return enemigoRepository.findAll();
    }

    public Optional<Enemigo> buscarPorId(Integer id) {
        return enemigoRepository.findById(id);
    }

    public Enemigo crear(Enemigo enemigo) {
        enemigo.setId(null);
        return enemigoRepository.save(enemigo);
    }
}

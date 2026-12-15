package com.mru.proyecto.services;

import com.mru.proyecto.models.Combate;
import com.mru.proyecto.models.Enemigo;
import com.mru.proyecto.models.Personaje;
import com.mru.proyecto.repository.CombateRepository;
import com.mru.proyecto.repository.EnemigoRepository;
import com.mru.proyecto.repository.PersonajeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CombateService {

    private final CombateRepository combateRepository;
    private final PersonajeRepository personajeRepository;
    private final EnemigoRepository enemigoRepository;

    public CombateService(
            CombateRepository combateRepository,
            PersonajeRepository personajeRepository,
            EnemigoRepository enemigoRepository
    ) {
        this.combateRepository = combateRepository;
        this.personajeRepository = personajeRepository;
        this.enemigoRepository = enemigoRepository;
    }
    
    public List<Combate> listar() {
        return combateRepository.findAll();
    }
    
    public Optional<Combate> buscarPorId(Integer id) {
        return combateRepository.findById(id);
    }
    
    @Transactional
    public Combate iniciar(Combate solicitud) {
        if (solicitud.getPersonajeId() == null || solicitud.getEnemigoId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Se requieren personajeId y enemigoId"
            );
        }

        Personaje personaje = personajeRepository.findById(solicitud.getPersonajeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe ese personaje"
                ));
        Enemigo enemigo = enemigoRepository.findById(solicitud.getEnemigoId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe ese enemigo"
                ));

        if (personaje.getVida() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El personaje no tiene vida para combatir"
            );
        }

        Combate combate = new Combate();
        combate.setPersonajeId(personaje.getId());
        combate.setEnemigoId(enemigo.getId());
        combate.setVidaPersonajeActual(personaje.getVida());
        combate.setVidaEnemigoActual(enemigo.getVida());
        combate.setEstado("EN_CURSO");
        return combateRepository.save(combate);
    }
    
    @Transactional
    public Combate atacar(Integer combateId) {
        Combate combate = combateRepository.findById(combateId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe ese combate"
                ));

        if (!"EN_CURSO".equals(combate.getEstado())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El combate ya terminó"
            );
        }

        Personaje personaje = personajeRepository.findById(combate.getPersonajeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe ese personaje"
                ));
        Enemigo enemigo = enemigoRepository.findById(combate.getEnemigoId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe ese enemigo"
                ));

        int dañoAlEnemigo = Math.max(1, personaje.getAtaque() - enemigo.getDefensa());
        int vidaEnemigo = Math.max(0, combate.getVidaEnemigoActual() - dañoAlEnemigo);
        combate.setVidaEnemigoActual(vidaEnemigo);

        if (vidaEnemigo == 0) {
            combate.setEstado("VICTORIA");
            personaje.setExperiencia(
                    personaje.getExperiencia() + enemigo.getRecompensaExperiencia()
            );
        } else {
            int dañoAlPersonaje = Math.max(1, enemigo.getAtaque() - personaje.getDefensa());
            int vidaPersonaje = Math.max(
                    0, combate.getVidaPersonajeActual() - dañoAlPersonaje
            );
            combate.setVidaPersonajeActual(vidaPersonaje);
            personaje.setVida(vidaPersonaje);

            if (vidaPersonaje == 0) {
                combate.setEstado("DERROTA");
            }
        }

        personajeRepository.save(personaje);
        return combateRepository.save(combate);
    }
}
package com.mru.proyecto.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

/** Enemigo que puede aparecer durante la exploración y combatir al personaje. */
@Data
@Entity
public class Enemigo {

    /** Identificador generado por PostgreSQL. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Nombre que verá el jugador. */
    private String nombre;

    /** Estadísticas iniciales y recompensa del enemigo. */
    private int vida = 30;
    private int ataque = 8;
    private int defensa = 2;
    private int recompensaExperiencia = 10;
}

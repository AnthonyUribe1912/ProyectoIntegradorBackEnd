package com.mru.proyecto.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Combate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer personajeId;
    private Integer enemigoId;

    private int vidaPersonajeActual;
    private int vidaEnemigoActual;

    private String estado;
}
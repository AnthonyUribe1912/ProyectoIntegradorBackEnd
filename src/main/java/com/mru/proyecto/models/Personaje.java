package com.mru.proyecto.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Personaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String clase;

    private int vida = 100;
    private int ataque = 10;
    private int defensa = 5;
    private int nivel = 1;
    private int experiencia = 0;
}
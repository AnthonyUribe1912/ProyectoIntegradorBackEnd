package com.mru.proyecto.repository;

import com.mru.proyecto.models.Combate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CombateRepository extends JpaRepository<Combate, Integer> {
}
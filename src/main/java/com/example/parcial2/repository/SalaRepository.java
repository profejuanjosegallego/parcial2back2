package com.example.parcial2.repository;

import com.example.parcial2.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, Long> {

    List<Sala> findByCineId(Long cineId);
    List<Sala> findByNombre(String nombre);
    List<Sala> findByTipo(String tipo);
}

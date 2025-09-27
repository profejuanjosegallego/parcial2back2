package com.example.parcial2.domain.repository;

import com.example.parcial2.domain.entities.Sala;
import com.example.parcial2.helpers.TipoSala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, Long> {
    //Trae las salas por su tipo
    List<Sala> findByTipo(TipoSala tipo);
}

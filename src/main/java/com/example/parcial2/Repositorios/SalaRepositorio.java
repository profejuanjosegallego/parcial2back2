package com.example.parcial2.Repositorios;
import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalaRepositorio extends JpaRepository<Sala, Long> {

    // Consulta personalizada: Encontrar todas las salas con una capacidad mínima.
    List<Sala> findByCapacidadGreaterThanEqual(Integer capacidadMinima);
}
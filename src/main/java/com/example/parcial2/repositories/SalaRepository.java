package com.example.parcial2.repositories;

import com.example.parcial2.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, Long> {

    // Consulta personalizada: listar salas por tipo
    @Query("SELECT s FROM Sala s WHERE s.tipo = :tipo")
    List<Sala> findByTipo(@Param("tipo") String tipo);
}

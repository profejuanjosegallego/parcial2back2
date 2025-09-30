package com.example.parcial2.repository;

import com.example.parcial2.models.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalaRepository extends JpaRepository<Sala, Long> {

    // Consulta personalizada: Buscar salas por tipo y capacidad mínima
    @Query("SELECT s FROM Sala s WHERE s.tipo = :tipo AND s.capacidad >= :capacidadMinima")
    List<Sala> findByTipoAndCapacidadGreaterThanEqual(@Param("tipo") String tipo, @Param("capacidadMinima") Integer capacidadMinima);

    // Método adicional para buscar salas por cine
    @Query("SELECT s FROM Sala s WHERE s.cine.id = :cineId")
    List<Sala> findByCineId(@Param("cineId") Long cineId);
}
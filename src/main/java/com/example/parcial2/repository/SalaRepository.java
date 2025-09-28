package com.example.parcial2.repository;

import com.example.parcial2.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalaRepository extends JpaRepository<Sala, Long> {

    // Consulta personalizada: buscar salas por tipo
    @Query("SELECT s FROM Sala s WHERE UPPER(s.tipo) = UPPER(:tipo)")
    List<Sala> findByTipo(@Param("tipo") String tipo);

    // Consulta adicional: buscar salas con capacidad mayor a un valor
    @Query("SELECT s FROM Sala s WHERE s.capacidad >= :capacidad")
    List<Sala> findByCapacidadMayorOIgual(@Param("capacidad") Integer capacidad);

    // Consulta adicional: buscar salas por ID de cine
    @Query("SELECT s FROM Sala s WHERE s.cine.id = :cineId")
    List<Sala> findByCineId(@Param("cineId") Long cineId);
}

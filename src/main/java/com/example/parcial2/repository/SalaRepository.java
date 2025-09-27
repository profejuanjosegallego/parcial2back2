package com.example.parcial2.repository;

import com.example.parcial2.Sala;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface SalaRepository extends JpaRepository<Sala, Long> {
    // Buscar salas por capacidad mínima
    @Query("SELECT s FROM Sala s WHERE s.capacidad >= :capacidad")
    List<Sala> findByCapacidadGreaterEqual(@Param("capacidad") Integer capacidad);
}

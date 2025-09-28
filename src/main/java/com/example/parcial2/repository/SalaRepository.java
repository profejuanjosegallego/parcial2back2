package com.example.parcial2.repository;

import com.example.parcial2.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, Long> {

    @Query("SELECT s FROM Sala s WHERE LOWER(s.tipo) = LOWER(:tipo) AND s.capacidad >= :minCap")
    List<Sala> findByTipoAndCapacidadMin(@Param("tipo") String tipo, @Param("minCap") Integer minCap);
}

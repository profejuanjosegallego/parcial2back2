package com.example.parcial2.repository;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface CineRepository extends JpaRepository<Cine, Long> {
    // Buscar cines por nombre (ejemplo de consulta personalizada)
    @Query("SELECT c FROM Cine c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    List<Cine> searchByNombre(@Param("nombre") String nombre);
}

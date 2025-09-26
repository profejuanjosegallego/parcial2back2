package com.example.parcial2.Repositorios;

import com.example.parcial2.modelos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CineRepositorio extends JpaRepository<Cine, Long> {

    // Consulta personalizada 1 (Query Method): Buscar un Cine por su NIT
    Optional<Cine> findByNit(String nit);

    // Consulta personalizada 2 (JPQL): Buscar el nombre del Cine por su ID (Opcional)
    // @Query("SELECT c.nombre FROM Cine c WHERE c.id = :id")
    // String findNombreById(Long id);
}
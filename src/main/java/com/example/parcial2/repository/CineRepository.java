package com.example.parcial2.repository;

import com.example.parcial2.models.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CineRepository extends JpaRepository<Cine, Long> {

    // Consulta personalizada: Buscar cines por nombre
    @Query("SELECT c FROM Cine c WHERE c.nombre LIKE %:nombre%")
    List<Cine> findByNombreContaining(@Param("nombre") String nombre);

    // Método adicional para buscar por NIT
    Optional<Cine> findByNit(String nit);
}
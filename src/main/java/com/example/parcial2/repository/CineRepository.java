package com.example.parcial2.repository;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CineRepository extends JpaRepository<Cine, Long> {

    // Consulta personalizada: buscar cines por NIT
    @Query("SELECT c FROM Cine c WHERE c.nit = :nit")
    Optional<Cine> findByNit(@Param("nit") String nit);

    // Consulta adicional: buscar cines por nombre (contiene)
    @Query("SELECT c FROM Cine c WHERE UPPER(c.nombre) LIKE UPPER(CONCAT('%', :nombre, '%'))")
    List<Cine> findByNombreContaining(@Param("nombre") String nombre);
}

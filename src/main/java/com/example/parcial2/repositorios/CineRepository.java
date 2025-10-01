package com.example.parcial2.repositorios;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CineRepository extends JpaRepository<Cine, Long> {

    // Consulta personalizada: buscar cine por nombre
    @Query("SELECT c FROM Cine c WHERE c.nombre = ?1")
    Cine findByNombre(String nombre);
}

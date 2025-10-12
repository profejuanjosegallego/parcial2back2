package com.example.parcial2.repositories;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CineRepository extends JpaRepository<Cine, Long> {

    // Consulta personalizada: buscar por NIT
    @Query("SELECT c FROM Cine c WHERE c.nit = :nit")
    Cine findByNit(@Param("nit") String nit);
}

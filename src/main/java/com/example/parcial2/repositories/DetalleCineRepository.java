package com.example.parcial2.repositories;

import com.example.parcial2.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DetalleCineRepository extends JpaRepository<DetalleCine, Long> {

    // Consulta personalizada: buscar por teléfono
    @Query("SELECT d FROM DetalleCine d WHERE d.telefono = :telefono")
    DetalleCine findByTelefono(@Param("telefono") String telefono);
}

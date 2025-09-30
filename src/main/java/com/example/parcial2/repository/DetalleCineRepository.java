package com.example.parcial2.repository;

import com.example.parcial2.models.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleCineRepository extends JpaRepository<DetalleCine, Long> {

    // Consulta personalizada: Buscar detalles de cines por ciudad
    @Query("SELECT d FROM DetalleCine d WHERE d.ciudad = :ciudad")
    List<DetalleCine> findByCiudad(@Param("ciudad") String ciudad);

    // Método adicional para buscar por teléfono
    DetalleCine findByTelefono(String telefono);
}
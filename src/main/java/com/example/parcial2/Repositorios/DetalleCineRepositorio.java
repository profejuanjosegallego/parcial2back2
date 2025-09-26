package com.example.parcial2.Repositorios;

import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {

    // Consulta personalizada: Encontrar los detalles de los cines ubicados en una ciudad específica.
    List<DetalleCine> findByCiudad(String ciudad);
}
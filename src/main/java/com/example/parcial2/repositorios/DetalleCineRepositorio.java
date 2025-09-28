package com.example.parcial2.repositorios;

import com.example.parcial2.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface DetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {
    // Buscar detalles de cines por ciudad
    List<DetalleCine> findByCiudad(String ciudad);
}

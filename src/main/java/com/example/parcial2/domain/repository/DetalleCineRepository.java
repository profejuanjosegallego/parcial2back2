package com.example.parcial2.domain.repository;

import com.example.parcial2.domain.entities.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleCineRepository extends JpaRepository<DetalleCine, Long> {
    // Trae los detallecine por ciudad
    List<DetalleCine> findByCiudad(String ciudad);
}

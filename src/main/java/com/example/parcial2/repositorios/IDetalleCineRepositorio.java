package com.example.parcial2.repositorios;

import com.example.parcial2.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {
    List<DetalleCine> findByCiudad (String ciudad);
}

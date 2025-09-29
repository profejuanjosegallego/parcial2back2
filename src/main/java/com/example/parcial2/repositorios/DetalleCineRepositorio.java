package com.example.parcial2.repositorios;

import com.example.parcial2.entidades.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DetalleCineRepositorio extends JpaRepository<DetalleCine, Integer> {
    List<DetalleCine> findByCiudad(String ciudad);
}

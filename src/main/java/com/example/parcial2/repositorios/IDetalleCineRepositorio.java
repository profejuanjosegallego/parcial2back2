package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {

    Iterable<DetalleCine>findByCiudad(String ciudad);
}

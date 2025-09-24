package com.example.parcial2.repositorios;

import com.example.parcial2.Modelo.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine,Integer> {

    // Buscar un detalle por ciudad exacta
    Optional<DetalleCine> findByCiudad(String ciudad);

}

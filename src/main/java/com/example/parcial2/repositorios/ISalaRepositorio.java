package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ISalaRepositorio extends JpaRepository<Sala, Long> {
    Optional<Sala>findByCantidad(String cantidad);
}

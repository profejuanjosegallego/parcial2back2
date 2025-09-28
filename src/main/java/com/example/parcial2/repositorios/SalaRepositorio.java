package com.example.parcial2.repositorios;

import com.example.parcial2.Sala;
import com.example.parcial2.ayudas.TipoCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface SalaRepositorio extends JpaRepository<Sala, Long> {
    // Buscar salas por tipo (2D, 3D, IMAX)
    List<Sala> findByTipo(TipoCine tipo);
}

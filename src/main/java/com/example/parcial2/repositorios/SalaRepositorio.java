package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalaRepositorio extends JpaRepository<Sala, Long> {
    List<Sala> findBynombre(String nombre);
    List<Sala> findBytipo(String tipo);

}
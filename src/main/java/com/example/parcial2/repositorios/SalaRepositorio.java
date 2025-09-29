package com.example.parcial2.repositorios;

import com.example.parcial2.entidades.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalaRepositorio extends JpaRepository<Sala, Integer> {
    List<Sala> findByTipo(String tipo);
}

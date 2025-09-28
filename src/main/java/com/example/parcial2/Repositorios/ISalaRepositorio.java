package com.example.parcial2.Repositorios;

import com.example.parcial2.Modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ISalaRepositorio extends JpaRepository<Sala ,Integer> {
    Optional<Sala>finById(Integer id);
}

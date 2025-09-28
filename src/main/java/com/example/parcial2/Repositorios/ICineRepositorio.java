package com.example.parcial2.Repositorios;

import com.example.parcial2.Modelos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICineRepositorio extends JpaRepository<Cine,Integer> {
    Optional<Cine>finByName(String nombre);
}

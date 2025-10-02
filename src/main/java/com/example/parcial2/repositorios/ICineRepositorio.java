package com.example.parcial2.repositorios;

import com.example.parcial2.ayudas.Ciudad;
import com.example.parcial2.modelos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ICineRepositorio  extends JpaRepository<Cine, Integer> {
   Optional<Cine>findbyNombre(String nombre);
}

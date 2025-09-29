package com.example.parcial2.repositorios;

import com.example.parcial2.entidades.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CineRepositorio extends JpaRepository<Cine, Integer> {
    List<Cine> findByNombreContainingIgnoreCase(String nombre);
}

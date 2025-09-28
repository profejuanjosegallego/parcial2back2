package com.example.parcial2.repositorios;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface CineRepositorio extends JpaRepository<Cine, Long> {
    // Buscar cines cuyo nombre coincida exactamente
    List<Cine> findByNombre(String nombre);

    // Si quieres que sea búsqueda parcial (contenga la palabra)
    List<Cine> findByNombreContainingIgnoreCase(String nombre);
}


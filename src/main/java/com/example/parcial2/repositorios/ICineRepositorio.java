package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICineRepositorio extends JpaRepository<Cine, Long>{

    /// Buscar por NIT:
    Optional<Cine> findByNit(String nit);

    /// Buscar por NOMBRE:
    List<Cine> findByNombre(String nombre);

}

package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICineRepositorio extends JpaRepository<Cine, Integer> {

    // Buscar cine por NIT en concreto
    Optional<Cine> findByNit(String nit);

    // Buscar cine por nombre en concreto
    Optional<Cine> findByNombre(String nombre);

    // Buscar cines que contengan cierto texto en el nombre
    List<Cine> findByNombreContaining(String nombre);

    // Buscar cines cuyo NIT empiece por...
    List<Cine> findByNitStartingWith(String prefijoNit);

    // Buscar cines por dirección exacta
    List<Cine> findByDireccion(String direccion);

}

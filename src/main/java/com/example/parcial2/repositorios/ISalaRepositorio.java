package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ISalaRepositorio extends JpaRepository<Sala, Integer> {

    Optional<Sala> findByNombre (String nombre);

    List<Sala> findByCapacidad (Integer capacidad);

    List<Sala> findByTipo (String tipo);
}

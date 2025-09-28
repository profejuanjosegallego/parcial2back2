package com.example.parcial2.repositorios;

import com.example.parcial2.ayudas.Tipo;
import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ISalaRepositorio extends JpaRepository <Sala, Integer> {
    List<Sala> findByNombre(String nombre);

    List<Sala> findByTipo(Tipo tipo);

    Optional<Sala> findByCapacidad(Integer capacidad);


}

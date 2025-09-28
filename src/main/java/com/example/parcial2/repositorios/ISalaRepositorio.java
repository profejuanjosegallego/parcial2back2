package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISalaRepositorio extends JpaRepository<Sala, Long> {

    /**
     * Busca una lista de salas por su tipo (ej. 2D, 3D, IMAX).
     *
     * @param tipo El tipo de sala por el que se desea filtrar.
     * @return Una {@link List} de {@link Sala} que coinciden con el tipo.
     */
    List<Sala> findByTipo(String tipo);

    /**
     * Busca una lista de salas por su capacidad exacta de asientos.
     *
     * @param capacidad La capacidad numérica de la sala por la que se desea filtrar.
     * @return Una {@link List} de {@link Sala} que tienen la capacidad especificada.
     */
    List<Sala> findByCapacidad(Integer capacidad);
}
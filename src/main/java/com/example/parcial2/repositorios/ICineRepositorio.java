package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ICineRepositorio extends JpaRepository<Cine, Long> {

    /**
     * Busca un {@link Cine} específico en la base de datos utilizando su Número de Identificación Tributaria (NIT).
     *
     * @param nit El NIT del cine a buscar (debe ser único).
     * @return Un {@link Optional} que contiene el objeto {@link Cine} si se encuentra, o un Optional vacío si no existe.
     */
    Optional<Cine> findByNit(String nit);
}
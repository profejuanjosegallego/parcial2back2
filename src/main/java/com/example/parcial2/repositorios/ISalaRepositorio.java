package com.example.parcial2.repositorios;

import com.example.parcial2.modulos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ISalaRepositorio extends JpaRepository<Sala,Long> {

    Optional<Sala>findById(Long id);

    List<Sala> findByNombre(String nombre);

    List<Sala> findByTipo(String tipo);

    List<Sala> findByIdCine(Long id);
}

package com.example.parcial2.repositorios;

import com.example.parcial2.modulos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICineRepositorio extends JpaRepository<Cine, Long> {

    Optional<Cine> findById(Long id);
    Iterable<Cine> findByIdIt(Integer id);

    Optional<Cine> findByNombre(String nombre);
    Iterable<Cine> findByNombreIt(String nombre);

    Optional<Cine> findByNit(String nit);

    List<Cine> findByIdDetalle(Long id);


}

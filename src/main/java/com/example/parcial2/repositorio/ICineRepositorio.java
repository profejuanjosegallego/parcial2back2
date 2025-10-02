package com.example.parcial2.repositorio;

import com.example.parcial2.modelos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICineRepositorio extends JpaRepository<Cine, Long> {

    List<Cine>finByNombre(String nombre);
    Optional<Cine> buscarDetallesConElNombre(String Nombre);
}

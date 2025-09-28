package com.example.parcial2.repository;

import com.example.parcial2.model.Cine;
import com.example.parcial2.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CineRepository  extends JpaRepository<Cine, Long>{

    Optional<Cine> findByNombre(String nombre);

    Optional<Cine> findByNit (String nit);
}

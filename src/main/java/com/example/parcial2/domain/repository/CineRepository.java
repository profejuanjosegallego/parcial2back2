package com.example.parcial2.domain.repository;

import com.example.parcial2.domain.entities.Cine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CineRepository extends JpaRepository<Cine, Long> {
    // Trae un cine por su nit en especifico
    Cine findByNit(String nit);
}

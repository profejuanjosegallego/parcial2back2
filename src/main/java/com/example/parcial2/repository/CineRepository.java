package com.example.parcial2.repository;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CineRepository extends JpaRepository<Cine, Long> {

    Optional<Cine> findByNit(String nit);
}









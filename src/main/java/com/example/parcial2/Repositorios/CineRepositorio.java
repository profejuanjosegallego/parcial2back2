package com.example.parcial2.repositorios;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CineRepositorio extends JpaRepository<Cine, Long> {

}
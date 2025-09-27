package com.example.parcial2.repositories;


import com.example.parcial2.models.Cine;
import com.example.parcial2.models.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface ISalaRepository extends JpaRepository<Sala, Integer> {

    Optional<Cine>GetByTipo (String tipo);
}


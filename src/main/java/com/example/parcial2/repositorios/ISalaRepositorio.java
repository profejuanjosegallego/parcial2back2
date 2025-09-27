package com.example.parcial2.repositorios;

import com.example.parcial2.ayudas.Tipos;
import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ISalaRepositorio extends JpaRepository<Sala, Integer> {

    //Buscar por Capacidad
    Optional<Sala> buscarPorCapacidad (String capacidad);
    //Buscar por Tipo
    List<Sala> buscarPorTipo(Tipos tipos);
}

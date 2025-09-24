package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Cine;

import java.util.Optional;

public interface ICineRepositorio  {
    Optional<Cine> findByNombre(String nombre);
    Optional<Cine>findBynit(String nit);

    Object save(Cine cine);
}
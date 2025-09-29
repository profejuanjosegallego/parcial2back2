package com.example.parcial2.servicios;

import com.example.parcial2.entidades.Cine;
import com.example.parcial2.repositorios.CineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    private CineRepositorio cineRepositorio;

    public Cine guardar(Cine cine) {
        return cineRepositorio.save(cine);
    }
}

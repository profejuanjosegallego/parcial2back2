package com.example.parcial2.servicios;

import com.example.parcial2.entidades.Sala;
import com.example.parcial2.repositorios.SalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    private SalaRepositorio salaRepositorio;

    public Sala guardar(Sala sala) {
        return salaRepositorio.save(sala);
    }
}

package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.repositorio.IRepositorioSala;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    private final IRepositorioSala salaRepositorio;

    @Autowired
    public SalaServicio(IRepositorioSala salaRepositorio) {
        this.salaRepositorio = salaRepositorio;
    }

    public Sala guardar(Sala sala) {
        return salaRepositorio.save(sala);
    }
}

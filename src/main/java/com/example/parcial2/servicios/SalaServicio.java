package com.example.parcial2.servicios;

import com.example.parcial2.Sala;
import com.example.parcial2.repositorios.SalaRepositorio;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    private final SalaRepositorio repositorio;

    public SalaServicio(SalaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Sala guardarSala(Sala sala) throws Exception {
        try {
            return repositorio.save(sala);
        } catch (Exception e) {
            throw new Exception("Error al guardar la sala: " + e.getMessage());
        }
    }
}

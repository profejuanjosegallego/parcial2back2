package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.repositorios.CineRepositorio;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    private final CineRepositorio repositorio;

    public CineServicio(CineRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Cine guardarCine(Cine cine) throws Exception {
        try {
            return repositorio.save(cine);
        } catch (Exception e) {
            throw new Exception("Error al guardar el cine: " + e.getMessage());
        }
    }
}

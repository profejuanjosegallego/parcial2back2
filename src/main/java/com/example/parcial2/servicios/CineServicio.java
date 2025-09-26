package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    private ICineRepositorio repositorio;

    public Cine guardar(Cine cine) throws Exception {
        try {
            return repositorio.save(cine);
        } catch (Exception error) {
            throw new Exception("Error cine no encontrado", error);
        }
    }
}

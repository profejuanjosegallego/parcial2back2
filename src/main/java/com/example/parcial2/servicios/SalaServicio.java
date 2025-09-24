package com.example.parcial2.servicios;

import com.example.parcial2.Modelo.Sala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    private ISalaRepositorio repositorio;

    public Sala guardarSala(Sala sala) throws Exception {
        try {
            return repositorio.save(sala);
        }catch (Exception e){
            throw new Exception("Error al guardar sala: " + e.getMessage());
        }
    }
}

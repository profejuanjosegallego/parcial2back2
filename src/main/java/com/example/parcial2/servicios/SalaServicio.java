package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    ISalaRepositorio repositorio;

    public Sala guardarSala(Sala datosSala) throws Exception{
        try {

            return repositorio.save(datosSala);

        } catch (Exception error) {

            throw new Exception("Error al guardar la sala ...");

        }
    }
}

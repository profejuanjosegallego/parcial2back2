package com.example.parcial2.servicios;


import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dto.CineDTO;
import com.example.parcial2.modelos.mapa.ImapaCine;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {



    @Autowired
    ISalaRepositorio repositorio;

    public Sala guardar(Sala datos) throws Exception {
        try {
            return repositorio.save(datos);
        } catch (Exception error) {
            throw new Exception("Error al guardar la sala");
        }
    }
}

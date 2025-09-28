package com.example.parcial2.Servicios;

import com.example.parcial2.Modelos.Sala;
import com.example.parcial2.Modelos.dtos.SalaDto;
import com.example.parcial2.Modelos.mapas.ISalaMapa;
import com.example.parcial2.Repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {
    @Autowired
    ISalaRepositorio repositorio;
    @Autowired
    ISalaMapa mapa;

    public SalaDto guardarSala(Sala datosSala)throws Exception{
        try {
            return this.mapa.convertir_a_dto(this.repositorio.save(datosSala));
        }catch (Exception error) {
            throw new Exception("upss fallamos"+error.getMessage());
        }
    }
}

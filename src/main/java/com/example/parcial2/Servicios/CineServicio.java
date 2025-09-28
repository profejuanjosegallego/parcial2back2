package com.example.parcial2.Servicios;

import com.example.parcial2.Modelos.Cine;
import com.example.parcial2.Modelos.dtos.CineDto;
import com.example.parcial2.Modelos.mapas.ICineMapa;
import com.example.parcial2.Repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {
    @Autowired
    ICineRepositorio repositorio;
    @Autowired
    ICineMapa mapa;

    public CineDto guardarCine(Cine datosCine)throws Exception{
        try {
            return this.mapa.convertir_a_dto(this.repositorio.save(datosCine));
        }catch (Exception error) {
            throw new Exception("upss fallamos"+error.getMessage());
        }
    }
}

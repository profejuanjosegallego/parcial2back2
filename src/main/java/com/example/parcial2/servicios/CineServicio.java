package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.mapas.IMapaCineDTO;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    ICineRepositorio repositorio;

    @Autowired
    IMapaCineDTO mapa;

    public CineDTO guardarCine(Cine datosCine) throws Exception{
        try{

            return mapa.convertir_modelo_a_dto(repositorio.save(datosCine));

        }catch (Exception error){

            throw new Exception("Error al guardar el cine ...");
        }
    }
}

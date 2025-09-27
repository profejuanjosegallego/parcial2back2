package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.repositorios.IcineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {
    @Autowired
    private IcineRepo repo;

    @Autowired
    private IMapaCine mapa;

    public CineDTO guardarCine(Cine datosCine)throws Exception{
        try {
            return this.mapa.convertir_a_dto(this.repo.save(datosCine));
        }catch (Exception error){
            throw new Exception("Error" + error.getMessage());
        }
    }
}

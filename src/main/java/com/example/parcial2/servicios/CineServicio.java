package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    private ICineRepositorio repositorio;
    @Autowired
    private IMapaCine mapa;

    public CineDTO guardarCine(Cine datoscine) throws Exception{
        try{
            return  this.mapa.convertirModeloAdto(this.repositorio.save(datoscine));
        }catch (Exception error){
            throw new Exception("Error" + error.getMessage());
        }
    }
}

package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.mapas.ICineMapa;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CineServicio {

    @Autowired
    ICineRepositorio repositorio;

    @Autowired
    ICineMapa mapa;

    public CineDTO guardarCine(Cine datosCine) throws Exception{
        try {
            return this.mapa.convertir_a_cineDto(this.repositorio.save(datosCine));
        }catch (Exception error){
            throw new Exception("Se presento un error"+error.getMessage());
        }
    }

    public List<CineDTO> buscarCines() throws Exception{
        try {
            return this.mapa.convertir_a_lista_cineDto(this.repositorio.findAll());
        } catch (Exception error) {
            throw new Exception("Error en la busqueda"+error.getMessage());
        }
    }

}

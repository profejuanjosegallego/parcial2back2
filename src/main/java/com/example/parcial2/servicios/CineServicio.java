package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.MensajesError;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.mapas.IMapaCineDTO;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    ICineRepositorio cineRepositorio;

    @Autowired
    IMapaCineDTO mapaCineDTO;

    /// GUARDAR cine

    public CineDTO guardarCine(Cine datosCine) throws Exception {
        try {
            return mapaCineDTO.convertirModeloDTO(cineRepositorio.save(datosCine));
        } catch (Exception e) {
            throw new Exception(MensajesError.ERROR_CINE.getDescripcion() + e.getMessage(), e);
        }
    }
}

package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.MensajesError;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.dtos.SalaDTO;
import com.example.parcial2.modelos.mapas.IMapaSalaDTO;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    ISalaRepositorio salaRepositorio;

    @Autowired
    IMapaSalaDTO mapaSalaDTO;

    /// GUARDAR sala

    public SalaDTO guardarSala(Sala datosSala) throws Exception {
        try {
            return mapaSalaDTO.convertirModeloDTO(salaRepositorio.save(datosSala));
        } catch (Exception e) {
            throw new Exception(MensajesError.ERROR_SALA.getDescripcion() + e.getMessage(), e);
        }
    }
}

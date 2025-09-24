package com.example.parcial2.servicio;

import com.example.parcial2.mensaje.MensajeError;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dto.SalaDTO;
import com.example.parcial2.modelos.mapa.IMAPASalaDTO;
import com.example.parcial2.repositorios.SalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
      SalaRepositorio repositorio;

    @Autowired
    IMAPASalaDTO mapper;

    public SalaDTO guardarSala(Sala sala) throws Exception {
        try {
            return mapper.convertir_a_dto(repositorio.save(sala));
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_SALA.getDescripcion() + ": " + error.getMessage());
        }
    }
}

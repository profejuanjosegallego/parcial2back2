package com.example.parcial2.servicio;

import com.example.parcial2.mensaje.MensajeError;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    ICineRepositorio repositorio;


    public Object guardarCine(Cine cine) throws Exception {
        try {
            return repositorio.save(cine);
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_SALA.getDescripcion() + ": " + error.getMessage());
        }
    }
}


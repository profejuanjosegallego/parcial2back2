package com.example.parcial2.servicio;

import com.example.parcial2.mensaje.MensajeError;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.DetalleCine;

import com.example.parcial2.mensaje.MensajeError;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.repositorios.ICineRepositorio;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    IDetalleCineRepositorio repositorio;


    public Object guardarDetalle(DetalleCine detalleCine) throws Exception {
        try {
            return repositorio.save(detalleCine);
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_SALA.getDescripcion() + ": " + error.getMessage());
        }
    }
}



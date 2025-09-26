package com.example.parcial2.servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    IDetalleCineRepositorio repositorio;

    public DetalleCine guardar(DetalleCine datos) throws Exception {
        try {
            return repositorio.save(datos);
        } catch (Exception error) {
            throw new Exception("Error al guardar el detalle del cine");
        }
    }
}


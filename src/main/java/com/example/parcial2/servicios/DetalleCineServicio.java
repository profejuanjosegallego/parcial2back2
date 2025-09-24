package com.example.parcial2.servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    IDetalleCineRepositorio repositorio;

    public DetalleCine guardarDetalleCine(DetalleCine datosDetallesCine) throws Exception{
        try{

            return repositorio.save(datosDetallesCine);

        }catch (Exception error) {

            throw new Exception("Error al guardar la sala ...");

        }
    }

}

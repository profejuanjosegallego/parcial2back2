package com.example.parcial2.Servicios;

import com.example.parcial2.Modelos.DetalleCine;
import com.example.parcial2.Modelos.dtos.DetalleCineDto;
import com.example.parcial2.Modelos.mapas.IDetalleCineMapa;
import com.example.parcial2.Repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {
    @Autowired
    IDetalleCineRepositorio repositorio;
    @Autowired
    IDetalleCineMapa mapa;

    public DetalleCineDto guardarDetalleCine(DetalleCine datosdetallecine)throws Exception{
        try {
            return this.mapa.convertir_a_dto(this.repositorio.save(datosdetallecine));
        }catch (Exception error) {
            throw new Exception("upss fallamos"+error.getMessage());
        }
    }
}

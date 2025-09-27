package com.example.parcial2.servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import com.example.parcial2.modelos.mapas.IMapaDetalleCineDTO;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    IDetalleCineRepositorio repositorio;

    @Autowired
    IMapaDetalleCineDTO mapa;

    @Autowired
    public DetalleCineServicio(IDetalleCineRepositorio repositorio, IMapaDetalleCineDTO mapa) {
        this.repositorio = repositorio;
        this.mapa = mapa;
    }

    //Servicio para guardar un detalle
    public DetalleCineDTO guardarDetalle(DetalleCine datosDetalle) throws Exception {
        try {
            DetalleCine detalleGuardado = repositorio.save(datosDetalle);
            return mapa.toDto(detalleGuardado);
        } catch (Exception error) {
            throw new Exception("Error al guardar el detalle: " + error.getMessage(), error);
        }
    }

}

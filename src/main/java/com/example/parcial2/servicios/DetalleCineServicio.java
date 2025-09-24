package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.MensajesError;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import com.example.parcial2.modelos.mapas.IMapaDetalleCineDTO;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    IDetalleCineRepositorio detalleCineRepositorio;

    @Autowired
    IMapaDetalleCineDTO mapaDetalleCineDTO;

    /// GUARDAR detalles del cine

    public DetalleCineDTO guardarDetalleCine(DetalleCine datosDetalleCine) throws Exception {
        try {
            return mapaDetalleCineDTO.convertirModeloDTO(detalleCineRepositorio.save(datosDetalleCine));
        } catch (Exception e) {
            throw new Exception(MensajesError.ERROR_DETALLE_CINE.getDescripcion() + e.getMessage(), e);
        }
    }
}

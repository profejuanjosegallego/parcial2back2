package com.example.parcial2.servicios;


import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import com.example.parcial2.modelos.mapas.IMapaDetalleCine;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    private IDetalleCineRepositorio repositorio;
    @Autowired
    private IMapaDetalleCine mapa;

    public DetalleCineDTO guardarDetalle(DetalleCine datosDetalleCine) throws Exception {
        try {
            return this.mapa.convertirModeloADto(this.repositorio.save(datosDetalleCine));
        } catch (Exception error) {
            throw new Exception("Error guardando el detalle del cine: " + error.getMessage());
        }
    }
}

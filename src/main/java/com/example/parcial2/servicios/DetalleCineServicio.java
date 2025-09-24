package com.example.parcial2.servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import com.example.parcial2.modelos.mapas.IDetalleCineMapa;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleCineServicio {

    @Autowired
    IDetalleCineRepositorio repositorio;

    @Autowired
    IDetalleCineMapa mapa;

    public DetalleCineDTO guardarDetalleCine(DetalleCine datosDetalleCine) throws Exception{
        try {
            return this.mapa.convertir_a_detalleCineDto(this.repositorio.save(datosDetalleCine));
        }catch (Exception error){
            throw new Exception("Se presento un error"+error.getMessage());
        }
    }

    public List<DetalleCineDTO> buscarDetallesCines() throws Exception{
        try {
            return this.mapa.convertir_a_lista_detalleCineDto(this.repositorio.findAll());
        } catch (Exception error) {
            throw new Exception("Error en la busqueda"+error.getMessage());
        }
    }
}

package com.example.parcial2.servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineGenericoDTO;
import com.example.parcial2.modelos.mapas.IMapaDetalleCine;
import com.example.parcial2.repositorios.IDetallesCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleCineServicio {
    @Autowired
    private IDetallesCineRepositorio repositorio;

    @Autowired
    private IMapaDetalleCine mapa;

    // 1. Guardar DetalleCine
    public DetalleCineGenericoDTO guardarDetalleCine(DetalleCine datosDetalleCine) throws Exception {
        try {
            return this.mapa.convertir_a_dto(this.repositorio.save(datosDetalleCine));
        } catch (Exception error) {
            throw new Exception("Error al guardar el detalle del cine: " + error.getMessage());
        }
    }

    // 2. Buscar DetalleCine por ID
    public DetalleCineGenericoDTO buscarDetalleCinePorId(Integer idDetalleCine) throws Exception {
        try {
            Optional<DetalleCine> detalleEncontrado = this.repositorio.findById(idDetalleCine);
            if (detalleEncontrado.isPresent()) {
                return this.mapa.convertir_a_dto(detalleEncontrado.get());
            } else {
                throw new Exception("No se encontró el detalle del cine con ID: " + idDetalleCine);
            }
        } catch (Exception error) {
            throw new Exception("Error al buscar el detalle del cine: " + error.getMessage());
        }
    }

    // 3. Buscar todos los DetallesCine
    public List<DetalleCineGenericoDTO> buscarTodosLosDetallesCine() throws Exception {
        try {
            return this.mapa.convertir_lista_a_dto(this.repositorio.findAll());
        } catch (Exception error) {
            throw new Exception("Error al listar los detalles de cines: " + error.getMessage());
        }
    }
}
package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineGenericoDTO;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

    @Service
    public class CineServicio {

        @Autowired
        private ICineRepositorio repositorio;

        @Autowired
        private IMapaCine mapa;

        // 1. Guardar Cine
        public CineGenericoDTO guardarCine(Cine datosCine) throws Exception {
            try {
                return this.mapa.convertir_a_dto(this.repositorio.save(datosCine));
            } catch (Exception error) {
                throw new Exception("Error al guardar el cine: " + error.getMessage());
            }
        }

        // 2. Buscar Cine por ID
        public CineGenericoDTO buscarCinePorId(Integer idCine) throws Exception {
            try {
                Optional<Cine> cineEncontrado = this.repositorio.findById(idCine);
                if (cineEncontrado.isPresent()) {
                    return this.mapa.convertir_a_dto(cineEncontrado.get());
                } else {
                    throw new Exception("No se encontró el cine con ID: " + idCine);
                }
            } catch (Exception error) {
                throw new Exception("Error al buscar el cine: " + error.getMessage());
            }
        }

        // 3. Buscar todos los Cines
        public List<CineGenericoDTO> buscarTodosLosCines() throws Exception {
            try {
                return this.mapa.convertir_lista_a_dto(this.repositorio.findAll());
            } catch (Exception error) {
                throw new Exception("Error al listar los cines: " + error.getMessage());
            }
        }

        // 4. Buscar Cines por nombre
        public List<CineGenericoDTO> buscarCinesPorNombre(String nombre) throws Exception {
            try {
                return this.mapa.convertir_lista_a_dto(this.repositorio.findByNombre(nombre));
            } catch (Exception error) {
                throw new Exception("Error al buscar los cines por nombre: " + error.getMessage());
            }
        }
    }

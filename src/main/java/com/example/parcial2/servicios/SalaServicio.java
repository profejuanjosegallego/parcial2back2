package com.example.parcial2.servicios;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaGenericoDTO;
import com.example.parcial2.modelos.mapas.IMapaSala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class SalaServicio {
    @Autowired
    private ISalaRepositorio repositorio;

    @Autowired
    private IMapaSala mapa;
    // 1. Guardar Sala
    public SalaGenericoDTO guardarSala(Sala datosSala)throws Exception {
        try {
            return this.mapa.convertir_a_dto(this.repositorio.save(datosSala));
        } catch (Exception error) {
            throw new Exception("Error al guardar la sala: "+ error.getMessage());
        }
    }
    // 2. Buscar Sala por ID
    public SalaGenericoDTO buscarSalaPorId(Integer idSala) throws Exception {
        try {
            Optional<Sala> salaEncontrada = this.repositorio.findById(idSala);
            if (salaEncontrada.isPresent()) {
                return this.mapa.convertir_a_dto(salaEncontrada.get());
            } else {
                throw new Exception("No se encontró la sala con ID: " + idSala);
            }
        } catch (Exception error) {
            throw new Exception("Error al buscar la sala: " + error.getMessage());
        }
    }

    // 3. Buscar todas las Salas
    public List<SalaGenericoDTO> buscarTodasLasSalas() throws Exception {
        try {
            return this.mapa.convertir_lista_a_dto(this.repositorio.findAll());
        } catch (Exception error) {
            throw new Exception("Error al listar las salas: " + error.getMessage());
        }
    }

    // 4. Buscar Salas por nombre
    public List<SalaGenericoDTO> buscarSalasPorNombre(String nombre) throws Exception {
        try {
            return this.mapa.convertir_lista_a_dto(this.repositorio.findByNombre(nombre));
        } catch (Exception error) {
            throw new Exception("Error al buscar las salas por nombre: " + error.getMessage());
        }
    }
}

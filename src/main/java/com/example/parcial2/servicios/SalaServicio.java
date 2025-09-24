package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.dtos.SalaDTO;
import com.example.parcial2.modelos.mapas.ISalaMapa;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaServicio {

    @Autowired
    ISalaRepositorio repositorio;

    @Autowired
    ISalaMapa mapa;

    public SalaDTO guardarSala(Sala datosSala) throws Exception{
        try {
            return this.mapa.convertir_a_salaDto(this.repositorio.save(datosSala));
        }catch (Exception error){
            throw new Exception("Se presento un error"+error.getMessage());
        }
    }

    public List<SalaDTO> buscarSalas() throws Exception{
        try {
            return this.mapa.convertir_a_lista_salaDto(this.repositorio.findAll());
        } catch (Exception error) {
            throw new Exception("Error en la busqueda"+error.getMessage());
        }
    }
}

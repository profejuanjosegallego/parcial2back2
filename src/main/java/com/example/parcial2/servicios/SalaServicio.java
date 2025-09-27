package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import com.example.parcial2.modelos.mapas.IMapaSalaDTO;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    ISalaRepositorio repositorio;

    @Autowired
    IMapaSalaDTO mapa;

    @Autowired
    public SalaServicio(ISalaRepositorio repositorio, IMapaSalaDTO mapa) {
        this.repositorio = repositorio;
        this.mapa = mapa;
    }

    public SalaDTO guardarSala(Sala datosSala) throws Exception {
        try {
            Sala salaGuardada = repositorio.save(datosSala);
            return mapa.toDto(salaGuardada);
        } catch (Exception error) {
            throw new Exception("Error al guardar la sala: " + error.getMessage(), error);
        }
    }
}
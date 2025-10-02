package com.example.parcial2.servicios;


import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import com.example.parcial2.modelos.dtos.SalaDTO;
import com.example.parcial2.modelos.mapas.IMapaSala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    private ISalaRepositorio repositorio;
    @Autowired
    private IMapaSala mapa;

    public SalaDTO guardarSala(Sala datosSala) throws Exception {
        try {
            return this.mapa.convertirModeloADto(this.repositorio.save(datosSala));
        } catch (Exception error) {
            throw new Exception("Error guardando el detalle del cine: " + error.getMessage());
        }
    }
}

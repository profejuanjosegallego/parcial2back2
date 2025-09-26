package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import com.example.parcial2.modelos.mapas.IMapaSala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    ISalaRepositorio repositorio;

    @Autowired
    IMapaSala mapa;

    public SalaDTO guardar(Sala salacine)throws Exception{
        try{

            return mapa.convertirModeloADto(repositorio.save(salacine));

        }catch(Exception error){
            throw new Exception("Error cine no encontrado", error);

        }
    }
}

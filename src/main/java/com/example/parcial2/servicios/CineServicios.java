package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dto.CineDTO;
import com.example.parcial2.modelos.mapa.ImapaCine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicios {

    @Autowired
    ICineRepositorio repositorio;

    @Autowired
    ImapaCine mapa;

    public CineDTO guardar(Cine datos)throws Exception{

        try {

            return this.mapa.convertir(
                    this.repositorio.save(datos));

        }catch (Exception error){
            throw new Exception("Error, no te da");
        }
    }
}

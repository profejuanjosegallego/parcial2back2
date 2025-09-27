package com.example.parcial2.services;

import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.mapper.ImapaCine;
import com.example.parcial2.models.Cine;
import com.example.parcial2.repositories.ICineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineService {

    @Autowired
    ICineRepository repositorio;

    @Autowired
    ImapaCine mapa;

    public CineDTO guardar(Cine datos) throws Exception {

        try {

            return this.mapa.convertitr(this.repositorio.save(datos));

        } catch (Exception error) {
            throw  new Exception("Error");
        }

    }
}

package com.example.parcial2.service;

import com.example.parcial2.Cine;
import com.example.parcial2.repositorios.CineRepositorio;
import com.example.parcial2.DTO.CineDTO;
import org.springframework.stereotype.Service;


@Service
public class CineServicio {


    private final CineRepositorio cineRepositorio;


    public CineServicio(CineRepositorio cineRepositorio) {
        this.cineRepositorio = cineRepositorio;
    }


    public Cine guardarCine(CineDTO cineDTO) {

        Cine cineEntity = mapToEntity(cineDTO);


        return cineRepositorio.save(cineEntity);
    }


    private Cine mapToEntity(CineDTO dto) {
        Cine cine = new Cine();
        cine.setNombre(dto.getNombre());
        cine.setNit(dto.getNit());

        return cine;
    }
}
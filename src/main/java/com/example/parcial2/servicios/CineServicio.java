package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.NuevoCineDTO;
import com.example.parcial2.mapper.CineMapper;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {
    @Autowired
    private ICineRepositorio cineRepositorio;

    @Autowired
    private CineMapper cineMapper;

    public Long crearCineYRetornarId(NuevoCineDTO nuevoCineDTO) {
        Cine cine = cineMapper.nuevoCineDtoACine(nuevoCineDTO);
        cineRepositorio.save(cine);
        return cine.getId();
    }
}

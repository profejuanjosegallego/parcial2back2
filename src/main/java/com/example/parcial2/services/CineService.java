package com.example.parcial2.services;

import com.example.parcial2.models.Cine;
import com.example.parcial2.models.DTOs.CineDTO;
import com.example.parcial2.models.mapper.IMapperCine;
import com.example.parcial2.repositories.ICineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineService {

    @Autowired // for dependency injection
    private ICineRepository cineRepository;

    @Autowired
    private IMapperCine cineMapper;

    public CineDTO guardarCine(Cine datosCine) throws Exception {
        try {
            return cineMapper.toDto(cineRepository.save(datosCine));
        } catch (Exception error) {
            throw new Exception("Fallo en el procedimiento " + error.getMessage());
        }
    }
}

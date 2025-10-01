package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.repositorios.CineRepository;
import org.springframework.stereotype.Service;

@Service

public class CineServicios {
    private final CineRepository cineRepository;

    public CineServicios(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    public Cine guardar(Cine cine) {
        return cineRepository.save(cine);
    }
}

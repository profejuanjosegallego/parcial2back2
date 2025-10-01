package com.example.parcial2.servicios;

import com.example.parcial2.Sala;
import com.example.parcial2.repositorios.SalaRepository;
import org.springframework.stereotype.Service;

@Service

public class SalaServicios {
    private final SalaRepository salaRepository;

    public SalaServicios(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public Sala guardar(Sala sala) {
        return salaRepository.save(sala);
    }
}


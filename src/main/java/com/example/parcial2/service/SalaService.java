package com.example.parcial2.service;

import com.example.parcial2.Sala;
import com.example.parcial2.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    @Autowired
    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public Sala guardarSala(Sala sala) {
        return salaRepository.save(sala);
    }
}















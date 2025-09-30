package com.example.parcial2.service;

import com.example.parcial2.models.Sala;
import com.example.parcial2.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaService {

    @Autowired
    private SalaRepository salaRepository;

    /**
     * Guarda una sala en la base de datos
     * @param sala La sala a guardar
     * @return La sala guardada con el ID asignado
     */
    public Sala guardar(Sala sala) {
        return salaRepository.save(sala);
    }
}
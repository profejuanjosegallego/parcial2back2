package com.example.parcial2.service;

import com.example.parcial2.models.Cine;
import com.example.parcial2.repository.CineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineService {

    @Autowired
    private CineRepository cineRepository;

    /**
     * Guarda un cine en la base de datos
     * @param cine El cine a guardar
     * @return El cine guardado con el ID asignado
     */
    public Cine guardar(Cine cine) {
        return cineRepository.save(cine);
    }
}
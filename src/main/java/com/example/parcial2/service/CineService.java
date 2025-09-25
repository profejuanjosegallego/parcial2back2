package com.example.parcial2.service;

import com.example.parcial2.Cine;
import com.example.parcial2.repository.CineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CineService {

    private final CineRepository cineRepository;

    @Autowired
    public CineService(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    @Transactional
    public Cine guardarCine(Cine cine) {

        if (cine.getDetalle() != null) {
            cine.getDetalle().setCine(cine);
        }

        if (cine.getSalas() != null) {
            cine.getSalas().forEach(sala -> sala.setCine(cine));
        }

        return cineRepository.save(cine);
    }
}



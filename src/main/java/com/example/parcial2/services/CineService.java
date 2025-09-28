package com.example.parcial2.services;

import com.example.parcial2.model.Cine;
import com.example.parcial2.repository.CineRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CineService {

    private final CineRepository cineRepository;

    public CineService(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    public List<Cine> getAllCines() {
        return cineRepository.findAll();
    }

    public Optional<Cine> getCineById(Long id) {
        return cineRepository.findById(id);
    }

    public Optional<Cine> getCineByNombre(String nombre) {
        return cineRepository.findByNombre(nombre);
    }

    public Optional<Cine> getCineByNit(String nit) {
        return cineRepository.findByNit(nit);
    }

    public Cine saveCine(Cine cine) {
        return cineRepository.save(cine);
    }

    public void deleteCine(Long id) {
        cineRepository.deleteById(id);
    }
}


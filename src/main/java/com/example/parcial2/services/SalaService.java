package com.example.parcial2.services;

import com.example.parcial2.model.Sala;
import com.example.parcial2.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public List<Sala> getAllSalas() {
        return salaRepository.findAll();
    }

    public Optional<Sala> getSalaById(Long id) {
        return salaRepository.findById(id);
    }

    public List<Sala> getSalasByCine(Long cineId) {
        return salaRepository.findByCineId(cineId);
    }

    // Buscar por nombre
    public List<Sala> getSalasByNombre(String nombre) {
        return salaRepository.findByNombre(nombre);
    }

    // Buscar por tipo
    public List<Sala> getSalasByTipo(String tipo) {
        return salaRepository.findByTipo(tipo);
    }

    public Sala saveSala(Sala sala) {
        return salaRepository.save(sala);
    }

    public void deleteSala(Long id) {
        salaRepository.deleteById(id);
    }
}

package com.example.parcial2.services;

import com.example.parcial2.Sala;
import com.example.parcial2.exceptions.ServiceException;
import com.example.parcial2.repositories.SalaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import jakarta.persistence.EntityNotFoundException;

@Service
public class SalaService {

    private final SalaRepository salaRepo;

    public SalaService(SalaRepository salaRepo) {
        this.salaRepo = salaRepo;
    }

    @Transactional
    public Sala save(Sala sala) {
        try {
            if (sala.getCapacidad() == null || sala.getCapacidad() <= 0) {
                throw new ServiceException("Capacidad debe ser mayor que 0");
            }
            return salaRepo.save(sala);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            throw new ServiceException("Error guardando Sala", e);
        }
    }

    public List<Sala> findAll() {
        return salaRepo.findAll();
    }

    public Sala findById(Long id) {
        return salaRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Sala no encontrada"));
    }

    public List<Sala> findByTipo(String tipo) {
        return salaRepo.findByTipo(tipo);
    }
}

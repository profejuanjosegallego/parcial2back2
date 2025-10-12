package com.example.parcial2.services;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.exceptions.ServiceException;
import com.example.parcial2.mappers.CineMapper;
import com.example.parcial2.repositories.CineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import jakarta.persistence.EntityNotFoundException;

@Service
public class CineService {

    private final CineRepository cineRepository;

    public CineService(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    @Transactional
    public CineDTO save(Cine cine) {
        try {
            if (cine.getNit() == null || cine.getNit().isBlank()) {
                throw new ServiceException("NIT no puede ser vacío");
            }
            Cine existing = cineRepository.findByNit(cine.getNit());
            if (existing != null) {
                throw new ServiceException("Ya existe un cine con ese NIT: " + cine.getNit());
            }
            Cine saved = cineRepository.save(cine);
            return CineMapper.toDto(saved);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            throw new ServiceException("Error guardando Cine", e);
        }
    }

    public List<Cine> findAll() {
        return cineRepository.findAll();
    }

    public CineDTO findById(Long id) {
        return CineMapper.toDto(cineRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cine no encontrado")));
    }
}

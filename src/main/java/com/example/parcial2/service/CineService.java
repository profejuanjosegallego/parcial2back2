package com.example.parcial2.service;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.mapper.CineMapper;
import com.example.parcial2.repository.CineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CineService {

    private final CineRepository cineRepository;
    private final CineMapper cineMapper;

    @Autowired
    public CineService(CineRepository cineRepository, CineMapper cineMapper) {
        this.cineRepository = cineRepository;
        this.cineMapper = cineMapper;
    }

    // Operación de guardado principal
    public CineDTO guardar(CineDTO cineDTO) {
        // Convertir DTO a entidad
        Cine cine = cineMapper.toEntity(cineDTO);

        // Guardar en la base de datos
        Cine cineGuardado = cineRepository.save(cine);

        // Convertir de vuelta a DTO y retornar
        return cineMapper.toDTO(cineGuardado);
    }

    // Operación de guardado alternativa que recibe entidad directamente
    public Cine guardar(Cine cine) {
        return cineRepository.save(cine);
    }
}

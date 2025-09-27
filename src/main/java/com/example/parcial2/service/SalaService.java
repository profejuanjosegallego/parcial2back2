package com.example.parcial2.service;

import com.example.parcial2.domain.entities.Cine;
import com.example.parcial2.domain.entities.Sala;
import com.example.parcial2.domain.repository.CineRepository;
import com.example.parcial2.domain.repository.SalaRepository;
import com.example.parcial2.dto.SalaCreateDTO;
import com.example.parcial2.dto.SalaResponseDTO;
import com.example.parcial2.mappers.SalaMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class SalaService {

    @Autowired
    private final SalaRepository salaRepository;
    @Autowired
    private final SalaMapper salaMapper;
    @Autowired
    private final CineRepository cineRepository;

    public SalaService(SalaRepository salaRepository, SalaMapper salaMapper, CineRepository cineRepository) {
        this.salaRepository = salaRepository;
        this.salaMapper = salaMapper;
        this.cineRepository = cineRepository;
    }

    // Metodo para crear
    public SalaResponseDTO createSala(SalaCreateDTO salaDto) {
        // Buscamos el cine
        Cine cine = cineRepository.findById(salaDto.getCineId())
                .orElseThrow(() -> new EntityNotFoundException("Cine no encontrado con el id " + salaDto.getCineId()));
        // despues de manejar la excepcion, se parsea de saladto a entidad
        Sala createdSala = salaMapper.toEntity(salaDto, cine);

        salaRepository.save(createdSala);
        // se guarda y se responde con un dto especifico para la lectura
        SalaResponseDTO savedSala = salaMapper.toResponseDto(createdSala);
        return savedSala;
    }

}

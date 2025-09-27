package com.example.parcial2.service;

import org.springframework.stereotype.Service;
import com.example.parcial2.repository.CineRepository;
import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.Cine;
import com.example.parcial2.mapper.CineMapper;

@Service
public class CineService {

    private final CineRepository cineRepository;

    public CineService(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    public CineDTO save(CineDTO dto) {
        Cine entity = CineMapper.toEntity(dto);
        Cine saved = cineRepository.save(entity);
        return CineMapper.toDto(saved);
    }
}

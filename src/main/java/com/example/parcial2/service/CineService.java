package com.example.parcial2.service;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.mapper.CineMapper;
import com.example.parcial2.repository.CineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CineService {

    private final CineRepository cineRepository;

    public CineService(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    @Transactional
    public Cine save(Cine cine) {
        return cineRepository.save(cine);
    }

    @Transactional
    public CineDTO save(CineDTO dto) {
        Cine entity = CineMapper.toEntity(dto);
        Cine saved = cineRepository.save(entity);
        return CineMapper.toDTO(saved);
    }
}

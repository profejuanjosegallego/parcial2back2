package com.example.parcial2.service;

import com.example.parcial2.Sala;
import com.example.parcial2.dto.SalaDTO;
import com.example.parcial2.mapper.SalaMapper;
import com.example.parcial2.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SalaService {

    private final SalaRepository salaRepository;
    private final SalaMapper salaMapper;

    @Autowired
    public SalaService(SalaRepository salaRepository, SalaMapper salaMapper) {
        this.salaRepository = salaRepository;
        this.salaMapper = salaMapper;
    }

    // Operación de guardado con DTO
    public SalaDTO guardar(SalaDTO salaDTO) {
        // Convertir DTO a entidad
        Sala sala = salaMapper.toEntity(salaDTO);

        // Guardar en la base de datos
        Sala salaGuardada = salaRepository.save(sala);

        // Convertir de vuelta a DTO y retornar
        return salaMapper.toDTO(salaGuardada);
    }

    // Operación de guardado que recibe entidad directamente
    public Sala guardar(Sala sala) {
        return salaRepository.save(sala);
    }
}

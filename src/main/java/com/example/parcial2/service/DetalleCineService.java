package com.example.parcial2.service;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.dto.DetalleCineDTO;
import com.example.parcial2.mapper.DetalleCineMapper;
import com.example.parcial2.repository.DetalleCineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DetalleCineService {

    private final DetalleCineRepository detalleCineRepository;
    private final DetalleCineMapper detalleCineMapper;

    @Autowired
    public DetalleCineService(DetalleCineRepository detalleCineRepository, DetalleCineMapper detalleCineMapper) {
        this.detalleCineRepository = detalleCineRepository;
        this.detalleCineMapper = detalleCineMapper;
    }

    // Operación de guardado con DTO
    public DetalleCineDTO guardar(DetalleCineDTO detalleCineDTO) {
        // Convertir DTO a entidad
        DetalleCine detalleCine = detalleCineMapper.toEntity(detalleCineDTO);

        // Guardar en la base de datos
        DetalleCine detalleGuardado = detalleCineRepository.save(detalleCine);

        // Convertir de vuelta a DTO y retornar
        return detalleCineMapper.toDTO(detalleGuardado);
    }

    // Operación de guardado que recibe entidad directamente
    public DetalleCine guardar(DetalleCine detalleCine) {
        return detalleCineRepository.save(detalleCine);
    }
}

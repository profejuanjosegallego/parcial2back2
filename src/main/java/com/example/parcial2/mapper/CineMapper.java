package com.example.parcial2.mapper;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.CineDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CineMapper {

    @Autowired
    private DetalleCineMapper detalleCineMapper;

    @Autowired
    private SalaMapper salaMapper;

    // Convertir de Entity a DTO
    public CineDTO toDTO(Cine cine) {
        if (cine == null) {
            return null;
        }

        CineDTO dto = new CineDTO();
        dto.setId(cine.getId());
        dto.setNombre(cine.getNombre());
        dto.setNit(cine.getNit());

        // Mapear DetalleCine usando el mapper específico
        if (cine.getDetalle() != null) {
            dto.setDetalle(detalleCineMapper.toDTO(cine.getDetalle()));
        }

        // Mapear lista de Salas usando el mapper específico
        if (cine.getSalas() != null && !cine.getSalas().isEmpty()) {
            dto.setSalas(salaMapper.toDTOList(cine.getSalas()));
        }

        return dto;
    }

    // Convertir de DTO a Entity
    public Cine toEntity(CineDTO dto) {
        if (dto == null) {
            return null;
        }

        Cine cine = new Cine();
        cine.setId(dto.getId());
        cine.setNombre(dto.getNombre());
        cine.setNit(dto.getNit());

        return cine;
    }

    // Convertir lista de entities a DTOs
    public List<CineDTO> toDTOList(List<Cine> cines) {
        if (cines == null) {
            return null;
        }
        return cines.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}

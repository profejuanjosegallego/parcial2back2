package com.example.parcial2.mapper;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.dto.DetalleCineDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DetalleCineMapper {

    // Convertir de Entity a DTO
    public DetalleCineDTO toDTO(DetalleCine detalleCine) {
        if (detalleCine == null) {
            return null;
        }

        DetalleCineDTO dto = new DetalleCineDTO();
        dto.setId(detalleCine.getId());
        dto.setDireccion(detalleCine.getDireccion());
        dto.setCiudad(detalleCine.getCiudad());
        dto.setTelefono(detalleCine.getTelefono());

        // Solo incluir el ID del cine para evitar referencias circulares
        if (detalleCine.getCine() != null) {
            dto.setCineId(detalleCine.getCine().getId());
        }

        return dto;
    }

    // Convertir de DTO a Entity (sin la referencia al cine para evitar problemas)
    public DetalleCine toEntity(DetalleCineDTO dto) {
        if (dto == null) {
            return null;
        }

        DetalleCine detalleCine = new DetalleCine();
        detalleCine.setId(dto.getId());
        detalleCine.setDireccion(dto.getDireccion());
        detalleCine.setCiudad(dto.getCiudad());
        detalleCine.setTelefono(dto.getTelefono());

        return detalleCine;
    }

    // Convertir lista de entities a DTOs
    public List<DetalleCineDTO> toDTOList(List<DetalleCine> detallesCine) {
        if (detallesCine == null) {
            return null;
        }
        return detallesCine.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Convertir lista de DTOs a entities
    public List<DetalleCine> toEntityList(List<DetalleCineDTO> detalleCineDTOs) {
        if (detalleCineDTOs == null) {
            return null;
        }
        return detalleCineDTOs.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}

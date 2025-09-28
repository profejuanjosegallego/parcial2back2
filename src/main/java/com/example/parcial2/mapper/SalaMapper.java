package com.example.parcial2.mapper;

import com.example.parcial2.Sala;
import com.example.parcial2.dto.SalaDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SalaMapper {

    // Convertir de Entity a DTO
    public SalaDTO toDTO(Sala sala) {
        if (sala == null) {
            return null;
        }

        SalaDTO dto = new SalaDTO();
        dto.setId(sala.getId());
        dto.setNombre(sala.getNombre());
        dto.setCapacidad(sala.getCapacidad());
        dto.setTipo(sala.getTipo());

        // Solo incluir el ID del cine para evitar referencias circulares
        if (sala.getCine() != null) {
            dto.setCineId(sala.getCine().getId());
        }

        return dto;
    }

    // Convertir de DTO a Entity (sin la referencia al cine para evitar problemas)
    public Sala toEntity(SalaDTO dto) {
        if (dto == null) {
            return null;
        }

        Sala sala = new Sala();
        sala.setId(dto.getId());
        sala.setNombre(dto.getNombre());
        sala.setCapacidad(dto.getCapacidad());
        sala.setTipo(dto.getTipo());

        return sala;
    }

    // Convertir lista de entities a DTOs
    public List<SalaDTO> toDTOList(List<Sala> salas) {
        if (salas == null) {
            return null;
        }
        return salas.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Convertir lista de DTOs a entities
    public List<Sala> toEntityList(List<SalaDTO> salaDTOs) {
        if (salaDTOs == null) {
            return null;
        }
        return salaDTOs.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}

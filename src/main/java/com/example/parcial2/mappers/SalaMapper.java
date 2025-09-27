package com.example.parcial2.mappers;

import com.example.parcial2.domain.entities.Cine;
import com.example.parcial2.domain.entities.Sala;
import com.example.parcial2.dto.SalaCreateDTO;
import com.example.parcial2.dto.SalaResponseDTO;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

// @Mapper le dice a MapStruct que genere el código de mapeo
@Mapper(componentModel = "spring") // Usamos componentModel="spring" si estás en un proyecto Spring
public interface SalaMapper {

    // Convertir de Entidad a DTO de Respuesta
    @Mapping(source = "cine.id", target = "cineId")
    SalaResponseDTO toResponseDto(Sala sala);

    // Convertir de DTO de Creación a Entidad
    @Mapping(target = "cine", source = "cine")
    Sala toEntity(SalaCreateDTO salaCreateDTO, Cine cine);
}
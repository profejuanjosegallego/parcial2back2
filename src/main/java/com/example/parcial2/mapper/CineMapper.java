package com.example.parcial2.mapper;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.ActualizarCineDTO;
import com.example.parcial2.dto.NuevoCineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CineMapper {
    Cine nuevoCineDtoACine (NuevoCineDTO nuevoCine);
}

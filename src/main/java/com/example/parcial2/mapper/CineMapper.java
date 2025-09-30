package com.example.parcial2.mapper;

import com.example.parcial2.models.Cine;
import com.example.parcial2.dto.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CineMapper {

    CineMapper INSTANCE = Mappers.getMapper(CineMapper.class);

    @Mapping(source = "detalle.direccion", target = "direccion")
    @Mapping(source = "detalle.ciudad", target = "ciudad")
    @Mapping(source = "detalle.telefono", target = "telefono")
    @Mapping(expression = "java(cine.getSalas() != null ? cine.getSalas().size() : 0)", target = "numeroSalas")
    CineDTO cineToDTO(Cine cine);

    @Mapping(target = "detalle", ignore = true)
    @Mapping(target = "salas", ignore = true)
    Cine dtoToCine(CineDTO cineDTO);
}
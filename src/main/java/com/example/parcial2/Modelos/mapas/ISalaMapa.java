package com.example.parcial2.Modelos.mapas;

import com.example.parcial2.Modelos.Sala;
import com.example.parcial2.Modelos.dtos.SalaDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ISalaMapa {
    @Mapping(source = "id",target = "id")
    @Mapping(source = "nombre",target = "nombre")
    @Mapping(source = "capacidad",target = "capacidad")
    @Mapping(source = "tipo",target = "tipo")
    SalaDto convertir_a_dto(Sala sala);
}

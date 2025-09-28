package com.example.parcial2.Modelos.mapas;

import com.example.parcial2.Modelos.Cine;
import com.example.parcial2.Modelos.dtos.CineDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ICineMapa {
    @Mapping(source = "id",target = "id")
    @Mapping(source = "nombre",target = "nombre")
    @Mapping(source = "nit",target = "nit")
    CineDto convertir_a_dto(Cine cine);
}

package com.example.parcial2.modulos.mapas;

import com.example.parcial2.modulos.Cine;
import com.example.parcial2.modulos.dtos.CineDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IMapaCine {
    @Mapping(source ="cine.nombre" ,target ="nombre" )
    @Mapping(source = "cine.capacidad",target = "capacidad")
    @Mapping(source = "cine.ciudad",target = "ciudad")
    CineDto convertirModeloADto(Cine cine);
}

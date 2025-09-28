package com.example.parcial2.modulos.mapas;

import com.example.parcial2.modulos.Cine;
import com.example.parcial2.modulos.dtos.CineDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IMapaCine {
    @Mapping(source ="nombre" ,target ="nombre" )
    @Mapping(source = "detalle.ciudad",target = "ciudad")
    CineDto convertirModeloADto(Cine cine);
}

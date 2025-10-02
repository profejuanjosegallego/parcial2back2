package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IMapaCine {
    @Mapping(source = "cine.nombre", target = "nombre")
    @Mapping(source = "nit",target = "nit")
    CineDto convertirModeloDto(Cine cine);
}

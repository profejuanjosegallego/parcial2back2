package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring")
public interface IMapaCine {
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "nit", target = "nit")
    CineDto convertirCine_Dto(Cine cine);
}

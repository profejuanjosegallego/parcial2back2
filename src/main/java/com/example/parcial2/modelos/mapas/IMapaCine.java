package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")

public interface IMapaCine {
    @Mapping(source = "nombre", target = "nombre")
    CineDTO convertir_a_dto(Cine cine);
    List<CineDTO>convertirListaADto(List<Cine> lista);
}

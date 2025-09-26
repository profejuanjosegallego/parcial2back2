package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCineDTO {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "nit", target = "nit")
    @Mapping(source = "cine", target = "cine")
    CineDTO convertir_modelo_a_dto(Cine cine);

    List<CineDTO> convertir_lista_a_dto(List<Cine> lista);
}



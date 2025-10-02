package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaGenericoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaSala {

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "capacidad", target = "capacidad")
    @Mapping(source = "tipo", target = "tipo")
    @Mapping(source = "cine.nombre", target = "nombreCine")
    SalaGenericoDTO convertir_a_dto(Sala sala);
    List<SalaGenericoDTO> convertir_lista_a_dto(List<Sala> lista);
}

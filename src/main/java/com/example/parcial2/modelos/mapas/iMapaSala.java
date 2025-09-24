package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface iMapaSala {
    iMapaSala INSTANCE = Mappers.getMapper(iMapaSala.class);

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "capacidad", target = "capacidad")
    @Mapping(source = "tipo", target = "tipo")
    @Mapping(source = "cine.nombre", target = "cine")
    SalaDTO ConvertirDTO(Sala sala);

    List<SalaDTO>ConvertirListaDTO(List<Sala> sala);
}

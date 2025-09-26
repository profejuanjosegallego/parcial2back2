package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaSala {

    IMapaSala INSTANCE= Mappers.getMapper(IMapaSala.class);

    @Mapping(source = "sala.nombre", target = "nombre")
    @Mapping(source = "sala.capacidad", target = "capacidad")
    @Mapping(source = "sala.tipo", target = "tipo")
    SalaDTO convertirModeloADto(Sala sala);

    List<SalaDTO> convertirModeloAListaDto(List<Sala>lista);
}

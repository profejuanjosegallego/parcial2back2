package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCineDTO {

    IMapaCineDTO INSTANCE = Mappers.getMapper(IMapaCineDTO.class);

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "detalleCine", target = "detalleCine")
    @Mapping(source = "salas", target = "salas")
    CineDTO convertirModeloDTO(Cine cine);

    List<CineDTO> convertirModeloListaDTOS(List<Cine> cines);
}

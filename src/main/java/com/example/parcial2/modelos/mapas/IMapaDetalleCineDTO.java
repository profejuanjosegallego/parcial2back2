package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaDetalleCineDTO {

    IMapaDetalleCineDTO INSTANCE = Mappers.getMapper(IMapaDetalleCineDTO.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "direccion", target = "direccion")
    @Mapping(source = "ciudad", target = "ciudad")
    @Mapping(source = "telefono", target = "telefono")
    DetalleCineDTO toDto(DetalleCine detalleCine);

    List<DetalleCineDTO> convertListToDto(List<DetalleCine> lista);
}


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

    @Mapping(source = "direccion", target = "direccion")
    @Mapping(source = "ciudad", target = "ciudad")
    @Mapping(source = "telefono", target = "telefono")
    DetalleCineDTO convertirModeloDTO(DetalleCine detalleCine);

    List<DetalleCineDTO> convertirModeloListaDTOS(List<DetalleCine> detalles);

}

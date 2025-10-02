package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineGenericoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaDetalleCine {

    @Mapping(source = "direccion", target = "direccion")
    @Mapping(source = "ciudad", target = "ciudad")
    @Mapping(source = "telefono", target = "telefono")
    @Mapping(source = "cine.nombre", target = "nombreCine")
    DetalleCineGenericoDTO convertir_a_dto(DetalleCine detalleCine);

    List<DetalleCineGenericoDTO> convertir_lista_a_dto(List<DetalleCine> lista);
}



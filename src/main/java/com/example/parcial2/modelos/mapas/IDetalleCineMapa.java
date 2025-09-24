package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IDetalleCineMapa {

    @Mapping(source = "cine.nombre", target = "nombre")
    @Mapping(source = "direccion", target = "direccion")
    @Mapping(source = "ciudad", target = "ciudad")
    @Mapping(source = "telefono", target = "telefono")
    DetalleCineDTO convertir_a_detalleCineDto (DetalleCine detalleCine);
    List<DetalleCineDTO> convertir_a_lista_detalleCineDto (List<DetalleCine> lista);
}

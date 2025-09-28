package com.example.parcial2.Modelos.mapas;

import com.example.parcial2.Modelos.DetalleCine;
import com.example.parcial2.Modelos.dtos.DetalleCineDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IDetalleCineMapa {
    @Mapping(source = "id",target = "id")
    @Mapping(source = "direccion",target = "direccion")
    @Mapping(source = "ciudad",target = "ciudad")
    @Mapping(source = "telefono",target = "telefono")
    DetalleCineDto convertir_a_dto(DetalleCine detalleCine);
}

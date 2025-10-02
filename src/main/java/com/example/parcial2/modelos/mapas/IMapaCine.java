package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineGenericoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCine {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "detalle.direccion", target = "direccion")
    @Mapping(source = "detalle.ciudad", target = "ciudad")
    @Mapping(source = "detalle.telefono", target = "telefono")
    CineGenericoDTO convertir_a_dto(Cine cine);

    List<CineGenericoDTO> convertir_lista_a_dto(List<Cine> lista);
}

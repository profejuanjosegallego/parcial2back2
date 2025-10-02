package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCine {
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target ="direccion", source = "detallecine.direccion")
    @Mapping(target = "telefono", source = "detallecine.telefono")
    @Mapping(target = "ciudad", source = "detallecine.ciudad")
    @Mapping(target = "tipo", source = "detallecine.tipo")
    CineDTO convertirModeloAdto(Cine cine);

    List<CineDTO> convertirListaADto(List<Cine> lista);
}

package com.example.parcial2.Modelo.mapas;

import com.example.parcial2.Modelo.Cine;
import com.example.parcial2.Modelo.dtos.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCineDTO {

    IMapaCineDTO INSTANCE = Mappers.getMapper(IMapaCineDTO.class);

    //convertir un modelo a DTO

    @Mapping(source = "id", target = "id")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "nit", target = "nit")
    CineDTO convertirADTO(Cine cine);

    List<CineDTO> convertirListaDTO(List<Cine> cines);

}

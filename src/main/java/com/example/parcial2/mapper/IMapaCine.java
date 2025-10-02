package com.example.parcial2.mapper;

import com.example.parcial2.dtos.CineDTO;
import com.example.parcial2.modelos.Cine;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper
public interface IMapaCine {

    @Mapping(source = "cine.nombre", target = "nombre")
    @Mapping(source = "cine.direccion", target = "direccion")
    @Mapping(source = "cine.ciudad", target = "ciudad")
    @Mapping(source = "cine.telefono", target = "telefono")

    //CineDTO convertirModeloADto
    CineDTO convertirModeloADto(Cine cine);
    Cine convertirDtoAModelo(CineDTO cineDTO);

    //Mapeo de Listas
    List<CineDTO> convertirListaADto(List<Cine> lista);
    List<Cine> convertirListaDto(List<CineDTO> lista);



}

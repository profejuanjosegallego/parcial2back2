package com.example.parcial2.modelos.mapa;


import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dto.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ImapaCine {

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "nit", target = "nit")

    CineDTO convertir(Cine cine);

}

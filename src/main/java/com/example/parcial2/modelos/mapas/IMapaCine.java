package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.ActualizarCineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCine {

    @Mapping(source = "detallecine.direccion", target = "direccion")
    @Mapping(source = "detallecine.ciudad",    target = "ciudad")
    @Mapping(source = "detallecine.telefono",  target = "telefono") // Integer -> String lo maneja MapStruct
    ActualizarCineDTO convertirModeloADto(Cine cine);

    List<ActualizarCineDTO> convertirListaADto(List<Cine> lista);
}

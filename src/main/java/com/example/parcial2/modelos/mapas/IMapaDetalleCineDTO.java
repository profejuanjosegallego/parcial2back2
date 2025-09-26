package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaDetalleCineDTO {

    @Mapping(source = "cine.id", target = "cineId")
    DetalleCineDTO convertir_modelo_a_dto(DetalleCine detalle);

    @Mapping(source = "cineId", target = "cine.id")
    DetalleCine convertir_dto_a_modelo(DetalleCineDTO dto);

    List<DetalleCineDTO> convertir_lista_a_dto(List<DetalleCine> lista);
}

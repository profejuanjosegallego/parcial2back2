package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaDetalleCine {
    DetalleCineDTO convertir_a_dto(DetalleCine detalleCine);

    List<DetalleCineDTO> convertir_lista_a_dto(List<DetalleCine> lista);

}

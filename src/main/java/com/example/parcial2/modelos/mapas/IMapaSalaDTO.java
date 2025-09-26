package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaSalaDTO {

    SalaDTO convertir_modelo_a_dto(Sala sala);
    Sala convertir_dto_a_modelo(SalaDTO dto);

    List<SalaDTO> convertir_lista_a_dto(List<Sala> lista);
}

package com.example.parcial2.modelos.mapa;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dto.SalaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper( componentModel = "spring")
public interface IMAPASalaDTO {
    IMAPASalaDTO INSTANCE= Mappers.getMapper(IMAPASalaDTO.class);


    @Mapping(source = "sala.nombre",target = "nombre")
    @Mapping(source = "sala.capacidad",target = "capacidad")
    @Mapping(source = "sala.tipo",target = "tipo")
    SalaDTO convertir_a_dto(Sala sala);



}

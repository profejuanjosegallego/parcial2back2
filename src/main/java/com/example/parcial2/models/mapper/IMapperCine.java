package com.example.parcial2.models.mapper;

import com.example.parcial2.models.Cine;
import com.example.parcial2.models.DTOs.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapperCine {
  @Mapping(source = "id", target = "id")
  @Mapping(source = "nombre", target = "nombre")
  @Mapping(source = "nit", target = "nit")
  @Mapping(source = "ciudad", target = "ciudad")
  @Mapping(source = "DetalleCine.tiposala", target = "tiposala")
  CineDTO toDto(Cine cine);

  List<CineDTO> listToDto(List<Cine> cine);
}

package com.example.parcial2.mapper;

import com.example.parcial2.Sala;
import com.example.parcial2.dto.NuevaSalaDTO;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface SalaMapper {
    Sala nuevaSalaDtoAsala (NuevaSalaDTO nuevaSala);
}

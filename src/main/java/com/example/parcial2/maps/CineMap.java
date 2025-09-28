package com.example.parcial2.maps;

import com.example.parcial2.Cine;
import com.example.parcial2.dtos.CineDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CineMap {
    CineDTO convertirADTO(Cine cine);
    List<CineDTO> convertirListaADTO(List<Cine> cines);
}


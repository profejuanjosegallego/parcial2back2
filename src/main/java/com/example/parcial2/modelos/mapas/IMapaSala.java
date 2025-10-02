package com.example.parcial2.modelos.mapas;


import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaSala {


    SalaDTO convertirModeloADto(Sala sala);
    List<SalaDTO> convertirListaADto(List<Sala> lista);
}

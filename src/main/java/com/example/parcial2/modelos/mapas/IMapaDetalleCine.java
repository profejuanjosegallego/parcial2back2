package com.example.parcial2.modelos.mapas;

import com.example.parcial2.ayudas.Tipo;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaDetalleCine {


    @Mapping(target = "tipo", expression = "java(extraerTipo(detallecine))")

    DetalleCineDTO convertirModeloADto(DetalleCine detallecine);

    List<DetalleCineDTO> convertirListaADto(List<DetalleCine> lista);


    default Tipo extraerTipo(DetalleCine d) {
        if (d == null) return null;
        Cine c = d.getCine();
        if (c == null || c.getSalas() == null || c.getSalas().isEmpty()) return null;
        // Regla de negocio: tomar el tipo de la primera sala
        Sala s = c.getSalas().get(0);
        return s != null ? s.getTipo() : null;
    }
}

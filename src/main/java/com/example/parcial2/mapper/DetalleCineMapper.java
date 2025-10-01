package com.example.parcial2.mapper;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.dto.NuevoDetalleDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DetalleCineMapper {
    DetalleCine nuevodetalleCineDtoAdetalleCine (NuevoDetalleDTO nuevoDetalle);
}

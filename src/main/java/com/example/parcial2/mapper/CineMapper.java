package com.example.parcial2.mapper;

import com.example.parcial2.Cine;
import com.example.parcial2.DetalleCine;
import com.example.parcial2.dto.CineDTO;

public class CineMapper {

    public static CineDTO toDTO(Cine cine) {
        if (cine == null) return null;
        String ciudad = (cine.getDetalle() != null) ? cine.getDetalle().getCiudad() : null;
        Integer totalSalas = (cine.getSalas() != null) ? cine.getSalas().size() : 0;
        return new CineDTO(
                cine.getId(),
                cine.getNombre(),
                cine.getNit(),
                ciudad,
                totalSalas
        );
    }

    public static Cine toEntity(CineDTO dto) {
        if (dto == null) return null;
        Cine cine = new Cine();
        cine.setId(dto.getId());
        cine.setNombre(dto.getNombre());
        cine.setNit(dto.getNit());

        if (dto.getCiudad() != null) {
            DetalleCine detalle = new DetalleCine();
            detalle.setCiudad(dto.getCiudad());
            detalle.setDireccion("N/A");
            detalle.setTelefono(null);
            cine.setDetalle(detalle); // mantiene la bidireccionalidad
        }
        return cine;
    }
}

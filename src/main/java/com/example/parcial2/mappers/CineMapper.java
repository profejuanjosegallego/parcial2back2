package com.example.parcial2.mappers;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.CineDTO;

public class CineMapper {

    public static CineDTO toDto(Cine c) {
        if (c == null) return null;
        CineDTO dto = new CineDTO();
        dto.setId(c.getId());
        dto.setNombre(c.getNombre());
        dto.setNit(c.getNit());
        if (c.getDetalle() != null) {
            dto.setDetalleId(c.getDetalle().getId());
        }
        return dto;
    }

    public static Cine toEntity(CineDTO dto) {
        if (dto == null) return null;
        Cine c = new Cine();
        c.setId(dto.getId());
        c.setNombre(dto.getNombre());
        c.setNit(dto.getNit());
        return c;
    }
}

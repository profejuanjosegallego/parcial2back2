package com.example.parcial2.modelos.mapas;
import com.example.parcial2.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.dtos.CineDTO;

public interface cineMapper {
    public static Cine toEntity(CineDTO dto) {
        Cine cine = new Cine();
        cine.setNombre(dto.getNombre());
        cine.setNit(dto.getNit());
        return cine;
    }

    public static CineDTO toDTO(Cine cine) {
        CineDTO dto = new CineDTO();
        dto.setNombre(cine.getNombre());
        dto.setNit(cine.getNit());
        return dto;
    }
}

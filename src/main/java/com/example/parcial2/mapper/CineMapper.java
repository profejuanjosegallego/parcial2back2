package com.example.parcial2.mapper;
import com.example.parcial2.Cine;
import com.example.parcial2.DetalleCine;
import com.example.parcial2.Sala;
import com.example.parcial2.dto.CineDTO;
import java.util.stream.Collectors;

public class CineMapper {

    public static CineDTO toDTO(Cine cine) {
        if (cine == null) {
            return null;
        }

        CineDTO dto = new CineDTO();
        dto.setId(cine.getId());
        dto.setNombre(cine.getNombre());
        dto.setNit(cine.getNit());

        //campos de la entidad relacionada DetalleCine
        if (cine.getDetalle() != null) {
            dto.setDireccion(cine.getDetalle().getDireccion());
            dto.setCiudad(cine.getDetalle().getCiudad());
        }

        //entidades Sala a una lista de Strings con sus nombres
        if (cine.getSalas() != null) {
            dto.setSalas(cine.getSalas().stream()
                    .map(Sala::getNombre) // Extrae el nombre de cada sala
                    .collect(Collectors.toList())); //Colecciona los nombres en una nueva lista
        }

        return dto;
    }

    public static Cine toEntity(CineDTO dto) {
        if (dto == null) {
            return null;
        }

        Cine cine = new Cine();
        cine.setId(dto.getId());
        cine.setNombre(dto.getNombre());
        cine.setNit(dto.getNit());

        //Creamos y asignamos la entidad DetalleCine
        DetalleCine detalle = new DetalleCine();
        detalle.setDireccion(dto.getDireccion());
        detalle.setCiudad(dto.getCiudad());

        detalle.setCine(cine);
        cine.setDetalle(detalle);

        return cine;
    }
}





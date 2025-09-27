package com.example.parcial2.mapper;

import com.example.parcial2.*;
import com.example.parcial2.dto.*;
import java.util.*;
import java.util.stream.*;

public class CineMapper {

    public static CineDTO toDto(Cine cine) {
        if (cine == null) return null;

        DetalleCine d = cine.getDetalle();
        DetalleCineDTO detalleDTO = (d == null) ? null :
                new DetalleCineDTO(d.getId(), d.getAforo(), d.getTelefono(), d.getHorario());

        List<SalaDTO> salas = (cine.getSalas() == null) ? Collections.emptyList() :
                cine.getSalas().stream()
                        .map(s -> new SalaDTO(s.getId(), s.getNombre(), s.getCapacidad()))
                        .collect(Collectors.toList());

        return new CineDTO(cine.getId(), cine.getNombre(), cine.getDireccion(), detalleDTO, salas);
    }

    public static Cine toEntity(CineDTO dto) {
        if (dto == null) return null;

        Cine cine = new Cine();
        cine.setId(dto.getId());
        cine.setNombre(dto.getNombre());
        cine.setDireccion(dto.getDireccion());

        if (dto.getDetalle() != null) {
            DetalleCine d = new DetalleCine();
            d.setId(dto.getDetalle().getId());
            d.setAforo(dto.getDetalle().getAforo());
            d.setTelefono(dto.getDetalle().getTelefono());
            d.setHorario(dto.getDetalle().getHorario());
            d.setCine(cine);
            cine.setDetalle(d);
        }

        if (dto.getSalas() != null) {
            List<Sala> salas = dto.getSalas().stream().map(sdto -> {
                Sala s = new Sala();
                s.setId(sdto.getId());
                s.setNombre(sdto.getNombre());
                s.setCapacidad(sdto.getCapacidad());
                s.setCine(cine);
                return s;
            }).collect(Collectors.toList());
            cine.setSalas(salas);
        }

        return cine;
    }
}

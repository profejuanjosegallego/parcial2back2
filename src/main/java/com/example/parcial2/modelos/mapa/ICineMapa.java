package com.example.parcial2.modelos.mapa;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.CineDTO;
import org.springframework.stereotype.Component;

@Component
public class ICinemapa {

    // De Entidad a DTO (Lectura)
    public CineDTO toDto(Cine cine) {
        if (cine == null) {
            return null;
        }

        CineDTO dto = new CineDTO();
        dto.setId(cine.getId());
        dto.setNombre(cine.getNombre());
        dto.setNit(cine.getNit());

        // Mapeo del detalle (abstracción de una relación OneToOne)
        if (cine.getDetalle() != null) {
            dto.setDireccion(cine.getDetalle().getDireccion());
        }

        return dto;
    }

    // De DTO a Entidad (Escritura/Guardado). Se usa para crear un nuevo Cine.
    public Cine toEntity(CineDTO dto) {
        if (dto == null) {
            return null;
        }

        Cine cine = new Cine();
        // El ID no se establece porque es autogenerado en la base de datos
        cine.setNombre(dto.getNombre());
        cine.setNit(dto.getNit());


        return cine;
    }
}
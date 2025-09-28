package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCine {

    // Conversión de Modelo -> DTO

    /**
     * Convierte una entidad {@link Cine} a un Objeto de Transferencia de Datos (DTO) {@link CineDTO}.
     *
     * {@code @Mapping} se usa para mapear el campo "detalle" de la entidad (que es un {@link DetalleCine})
     * al campo "detalleCine" en el DTO.
     *
     * @param cine La entidad {@link Cine} origen.
     * @return El DTO {@link CineDTO} resultante.
     */
    @Mapping(source = "detalle", target = "detalleCine") // porque en la entidad se llama detalle
    CineDTO convertirModeloADto(Cine cine);

    // Conversión de DTO -> Modelo

    /**
     * Convierte un DTO {@link CineDTO} de vuelta a una entidad {@link Cine}.
     *
     * {@code @Mapping} mapea el campo "detalleCine" del DTO al campo "detalle" de la entidad.
     *
     * @param cineDTO El DTO {@link CineDTO} origen.
     * @return La entidad {@link Cine} resultante.
     */
    @Mapping(source = "detalleCine", target = "detalle")
    Cine convertirDtoAModelo(CineDTO cineDTO);

    // Conversión de listas

    /**
     * Convierte una lista de entidades {@link Cine} a una lista de DTOs {@link CineDTO}.
     *
     * @param cines La lista de entidades {@link Cine} origen.
     * @return La lista de DTOs {@link CineDTO} resultante.
     */
    List<CineDTO> convertirListaADto(List<Cine> cines);

    /**
     * Convierte una lista de DTOs {@link CineDTO} a una lista de entidades {@link Cine}.
     *
     * @param cineDtos La lista de DTOs {@link CineDTO} origen.
     * @return La lista de entidades {@link Cine} resultante.
     */
    List<Cine> convertirListaAModelo(List<CineDTO> cineDtos);
}
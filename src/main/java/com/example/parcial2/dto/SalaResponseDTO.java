package com.example.parcial2.dto;

import com.example.parcial2.helpers.TipoSala;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalaResponseDTO { // DTO para operaciones de lectura

    private Long id;
    private String nombre;
    private Integer capacidad;
    private TipoSala tipo;

    // solo necesitamos el ID del Cine al que pertenece, no el objeto Cine completo
    //esto evita la serialización compleja de objetos anidados (el ciclo de referencia), aunque use JsonManagedReference.
    private Long cineId;
}
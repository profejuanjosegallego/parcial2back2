package com.example.parcial2.dto;

import com.example.parcial2.helpers.TipoSala;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalaCreateDTO { // DTO para operaciones de escritura
    private String nombre;
    private Integer capacidad;
    private TipoSala tipo;
    private Long cineId;
}
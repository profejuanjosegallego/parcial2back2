package com.example.parcial2.dto;

import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CineDTO {
    private Long id;
    private String nombre;
    private String direccion;
    private DetalleCineDTO detalle;
    private List<SalaDTO> salas;
}

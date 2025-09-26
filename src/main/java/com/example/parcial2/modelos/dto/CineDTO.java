package com.example.parcial2.modelos.dto;
import lombok.Data;

@Data
public class CineDTO {
    private Long id;
    private String nombre;
    private String nit;
    private String direccion; // Campo traído de DetalleCine
}

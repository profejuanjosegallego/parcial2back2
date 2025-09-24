package com.example.parcial2.modelos.dto;

public class SalaDTO {

    private String nombre;
    private Integer capacidad;
    private String tipo;

    public SalaDTO() {
    }

    public SalaDTO(String nombre, Integer capacidad, String tipo) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

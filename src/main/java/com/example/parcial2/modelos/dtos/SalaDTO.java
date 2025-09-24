package com.example.parcial2.modelos.dtos;

public class SalaDTO {
    private String nombre;
    private Integer capacidad;
    private String tipo;

    public SalaDTO() {
    }

    public SalaDTO(Integer capacidad, String tipo, String nombre) {
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}

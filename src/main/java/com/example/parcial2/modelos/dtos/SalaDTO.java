package com.example.parcial2.modelos.dtos;

import com.example.parcial2.ayudas.Tipo;

public class SalaDTO {
    private String nombre;
    private Integer capacidad;
    private Tipo tipo;

    public SalaDTO() {
    }

    public SalaDTO(String nombre, Integer capacidad, Tipo tipo) {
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

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
}

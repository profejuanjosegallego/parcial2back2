package com.example.parcial2.Modelos.dtos;

import com.example.parcial2.ayudas.TipoSala;
import jakarta.persistence.Column;

public class SalaDto {
    private Integer id;
    private String nombre;
    private int capacidad;
    private TipoSala tipo;

    public SalaDto() {
    }

    public SalaDto(Integer id, String nombre, int capacidad, TipoSala tipo) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public TipoSala getTipo() {
        return tipo;
    }

    public void setTipo(TipoSala tipo) {
        this.tipo = tipo;
    }
}

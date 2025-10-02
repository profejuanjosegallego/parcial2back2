package com.example.parcial2.modelos.dtos;

import com.example.parcial2.ayudas.Tipos;

public class SalaGenericoDTO {

    private Integer id;
    private String nombre;
    private Integer capacidad;
    private Tipos tipo;
    private String nombreCine;

    public SalaGenericoDTO() {
    }

    public SalaGenericoDTO(Integer id, String nombre, Integer capacidad, Tipos tipo, String nombreCine) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.nombreCine = nombreCine;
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

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Tipos getTipo() {
        return tipo;
    }

    public void setTipo(Tipos tipo) {
        this.tipo = tipo;
    }

    public String getNombreCine() {
        return nombreCine;
    }

    public void setNombreCine(String nombreCine) {
        this.nombreCine = nombreCine;
    }
}

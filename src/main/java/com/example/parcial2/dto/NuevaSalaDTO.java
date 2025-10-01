package com.example.parcial2.dto;

import com.example.parcial2.ayudas.EtipoSala;

public class NuevaSalaDTO {
    private Long id;
    private String nombre;
    private Integer capacidad;
    private EtipoSala tipo;
    private Long cineId;

    public NuevaSalaDTO() {
    }

    public NuevaSalaDTO(Long id, String nombre, Integer capacidad, EtipoSala tipo, Long cineId) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.cineId = cineId;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public EtipoSala getTipo() {
        return tipo;
    }

    public void setTipo(EtipoSala tipo) {
        this.tipo = tipo;
    }

    public Long getCineId() {
        return cineId;
    }

    public void setCineId(Long cineId) {
        this.cineId = cineId;
    }
}


package com.example.parcial2.modelos.dtos;

import com.example.parcial2.modelos.Cine;

public class CineDTO {

    private Cine cine;
    private Long id;
    private String nombre;
    private String nit;

    public CineDTO() {
    }

    public CineDTO(Cine cine, Long id, String nombre, String nit) {
        this.cine = cine;
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
    }

    public Cine getCine() {
        return cine;
    }

    public void setCine(Cine cine) {
        this.cine = cine;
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

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }
}

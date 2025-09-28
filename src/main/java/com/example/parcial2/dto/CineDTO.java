package com.example.parcial2.dto;

import java.util.List;

public class CineDTO {
    private Long id;
    private String nombre;
    private String nit;
    private DetalleCineDTO detalle;
    private List<SalaDTO> salas;

    // Constructors
    public CineDTO() {}

    public CineDTO(Long id, String nombre, String nit) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
    }

    // Getters and Setters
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

    public DetalleCineDTO getDetalle() {
        return detalle;
    }

    public void setDetalle(DetalleCineDTO detalle) {
        this.detalle = detalle;
    }

    public List<SalaDTO> getSalas() {
        return salas;
    }

    public void setSalas(List<SalaDTO> salas) {
        this.salas = salas;
    }
}

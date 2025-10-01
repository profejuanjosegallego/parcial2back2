package com.example.parcial2.dto;

public class ActualizarCineDTO {
    private String nombre;
    private String nit;

    public ActualizarCineDTO() {
    }

    public ActualizarCineDTO(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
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

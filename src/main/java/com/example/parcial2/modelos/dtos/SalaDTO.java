package com.example.parcial2.modelos.dtos;

public class SalaDTO {
    private String nombre;
    private String capacidad;
    private String tipo;
    private String nombreCine;

    public SalaDTO() {
    }

    public SalaDTO(String nombre, String capacidad, String tipo, String nombreCine) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.nombreCine = nombreCine;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombreCine() {
        return nombreCine;
    }

    public void setNombreCine(String nombreCine) {
        this.nombreCine = nombreCine;
    }
}

package com.example.parcial2.dto;

public class SalaDTO {
    private String tipo;
    private int capacidad;

    // Constructor
    public SalaDTO(String tipo, int capacidad) {
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    // Getters y setters
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
}

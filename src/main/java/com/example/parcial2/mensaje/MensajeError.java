package com.example.parcial2.mensaje;

public enum MensajeError {
    ERROR_GENERAL_SALA("No se pudo guardar la información de la sala");

    private final String descripcion;

    MensajeError(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}

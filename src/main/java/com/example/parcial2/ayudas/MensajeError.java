package com.example.parcial2.ayudas;

public enum MensajeError {

    CINE_NO_ENCONTRADO("El cine no se encuentra en la base de datos"),
    ERROR_GENERAL_API("Upps fallamos, el API tuvo un problema")
    ;

    private final String descripcion;

    MensajeError(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}

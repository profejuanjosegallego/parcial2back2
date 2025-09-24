package com.example.parcial2.ayudas;

public enum MensajesError {

    ERROR_CINE("🟥El cine que buscas no existe en la base de datos.🟥"),
    ERROR_SALA("🟥La sala que buscas no existe en la base de datos.🟥"),
    ERROR_DETALLE_CINE("🟥Los detalles que buscas no existen en la base de datos.🟥"),
    ERROR_API("🟥Ups! Hubo un error al procesar la API.🟥")

    ;

    private final String descripcion; // variable

    MensajesError(String descripcion) { // constructor
        this.descripcion = descripcion;
    }

    public String getDescripcion() { // getter sin setter pq no se modificará
        return descripcion;
    }
}

package com.example.parcial2.ayudas;

public enum ErrorMsg {
    ERROR_GENERAL_SALA_MSG("Hubo un problema guardando los datos otorgados en la tabla /Sala."),
    ERROR_GENERAL_CINE_MSG("Hubo un problema guardando los datos otorgados en la tabla /Cine."),
    ERROR_GENERAL_DETALLE_MSG("Hubo un problema guardando los datos otorgados en la tabla /DetalleCine.");

    private final String desc;

    ErrorMsg(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }
}

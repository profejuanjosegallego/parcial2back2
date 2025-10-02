package com.example.parcial2.ayudas;

public enum Tipo {
    DOS_D("2D"),
    TRES_D("3D"),
    IMAX("IMAX");

    private final String valor;

    Tipo(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return valor;
    }
}

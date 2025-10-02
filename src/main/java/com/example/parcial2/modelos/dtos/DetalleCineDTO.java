package com.example.parcial2.modelos.dtos;

import com.example.parcial2.ayudas.Tipo;

public class DetalleCineDTO {

    private String direccion;
    private String ciudad;
    private String telefono;
    private Tipo tipo;

    public DetalleCineDTO() {}

    public DetalleCineDTO(String direccion, String ciudad, String telefono, Tipo tipo) {
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.tipo = tipo;
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }
}

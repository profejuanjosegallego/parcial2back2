package com.example.parcial2.modelos.dtos;

import com.example.parcial2.ayudas.Ciudad;
import com.example.parcial2.ayudas.TipoSala;

public class CineDTO {

    private  String nombre;
    private  String direccion;
    private Number telefono;
    private Ciudad ciudad;
    private TipoSala tipo;

    public CineDTO() {
    }

    public CineDTO(String nombre, String direccion, Number telefono, Ciudad ciudad, TipoSala tipo) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Number getTelefono() {
        return telefono;
    }

    public void setTelefono(Number telefono) {
        this.telefono = telefono;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    public TipoSala getTipo() {
        return tipo;
    }

    public void setTipo(TipoSala tipo) {
        this.tipo = tipo;
    }
}

package com.example.parcial2.Modelos.dtos;

import jakarta.persistence.Column;

public class DetalleCineDto {
    private Integer id;
    private String direccion;
    private String ciudad;
    private int telefono;

    public DetalleCineDto() {
    }

    public DetalleCineDto(Integer id, String direccion, String ciudad, int telefono) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
}

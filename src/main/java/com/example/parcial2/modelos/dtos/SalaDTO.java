package com.example.parcial2.modelos.dtos;

public class SalaDTO {
    private String nombre;
    private Integer capacidad;
    private String tipo;
    private String direccion;
    private String ciudad;

    public SalaDTO(){

    }

    public SalaDTO(String nombre, Integer capacidad, String tipo, String direccion, String ciudad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
}

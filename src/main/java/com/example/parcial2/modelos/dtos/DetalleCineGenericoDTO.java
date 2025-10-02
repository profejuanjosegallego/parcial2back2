package com.example.parcial2.modelos.dtos;

import com.example.parcial2.ayudas.Ciudades;

public class DetalleCineGenericoDTO {
    private Integer id;
    private String direccion;
    private Ciudades ciudad;
    private String telefono;
    private String nombreCine;

    public DetalleCineGenericoDTO() {
    }

    public DetalleCineGenericoDTO(Integer id, String direccion, Ciudades ciudad, String telefono, String nombreCine) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.nombreCine = nombreCine;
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

    public Ciudades getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudades ciudad) {
        this.ciudad = ciudad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombreCine() {
        return nombreCine;
    }

    public void setNombreCine(String nombreCine) {
        this.nombreCine = nombreCine;
    }
}

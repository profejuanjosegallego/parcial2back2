package com.example.parcial2.modelos.dtos;

import com.example.parcial2.ayudas.Ciudades;

public class CineGenericoDTO {
    private Integer id;
    private String nombre;
    private String nit;
    private String direccion;
    private Ciudades ciudad;
    private String telefono;

    public CineGenericoDTO() {
    }

    public CineGenericoDTO(Integer id, String nombre, String nit,
                           String direccion, Ciudades ciudad, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Ciudades getCiudad() { return ciudad; }
    public void setCiudad(Ciudades ciudad) { this.ciudad = ciudad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}

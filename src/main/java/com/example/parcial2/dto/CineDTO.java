package com.example.parcial2.dto;
import java.util.List;
public class CineDTO {

    private Long id;
    private String nombre;
    private String nit;
    private String direccion; // Campo traído desde DetalleCine
    private String ciudad;    // Campo traído desde DetalleCine
    private List<String> salas; // Lista de los nombres de las salas

    // Constructor vacio
    public CineDTO() {
    }

    // Constructor de todos los campos
    public CineDTO(Long id, String nombre, String nit, String direccion, String ciudad, List<String> salas) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.salas = salas;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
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

    public List<String> getSalas() {
        return salas;
    }

    public void setSalas(List<String> salas) {
        this.salas = salas;
    }
}


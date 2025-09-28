package com.example.parcial2.Modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "direccion",nullable = false)
    private String direccion;
    @Column(name = "ciudad",nullable = false)
    private String ciudad;
    @Column(name = "telefono",nullable = false)
    private int telefono;

    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "relacioncinedetallecine")
    private Cine cines;


    public DetalleCine() {
    }

    public DetalleCine(Integer id, String direccion, String ciudad, int telefono) {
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

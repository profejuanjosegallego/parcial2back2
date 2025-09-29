package com.example.parcial2.entidades;

import jakarta.persistence.*;


import java.util.List;

@Entity
@Table (name = "cines")
public class Cine {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nombre", length = 50, nullable = false, unique = false)
    private String nombre;
    @Column(name = "nit", nullable = false, unique = true)
    private String nit;

    @OneToMany(mappedBy = "cine")
    private List<DetalleCine> detalles;

    public Cine() {
    }

    public Cine(Integer id, String nombre, String nit, List<DetalleCine> detalles) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.detalles = detalles;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public List<DetalleCine> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleCine> detalles) {
        this.detalles = detalles;
    }


}
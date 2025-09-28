package com.example.parcial2.Modelos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;

@Entity
@Table(name = "cines")
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nombre",nullable = false)
    private String nombre;
    @Column(name = "nit",nullable = false)
    private String nit;

    @OneToOne(mappedBy = "cine")
    @JsonManagedReference(value = "relacioncinedetallecine")
    @JoinColumn(name = "fk_detalle_cine", referencedColumnName = "id")
    private DetalleCine detalles_cine;

    @OneToMany(mappedBy = "cine")
    @JsonManagedReference(value = "relacioncinesalas")
    private ArrayList<Sala> salas;

    public Cine() {
    }

    public Cine(Integer id, String nombre, String nit) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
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
}
package com.example.parcial2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cines")
public class Cine {

    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Este campo es obligatorio")
    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    @NotNull(message = "Este campo es obligatorio")
    @Column(name = "nit", nullable = false, unique = true)
    private String nit;

    //Relacion entre cine y detalle
    @OneToOne(mappedBy = "cine")
    @JsonBackReference(value = "relacioncinedetalle")
    private DetalleCine detalleCine;

    //Relacion entre cine y salas
    @OneToMany(mappedBy = "cine")
    @JsonManagedReference(value = "relacioncinesala")
    private List<Sala> salas;

    public Cine(){

    }

    public Cine(Long id, String nombre, String nit) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
    }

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

    public DetalleCine getDetalleCine() {
        return detalleCine;
    }

    public void setDetalleCine(DetalleCine detalleCine) {
        this.detalleCine = detalleCine;
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public void setSalas(List<Sala> salas) {
        this.salas = salas;
    }
}
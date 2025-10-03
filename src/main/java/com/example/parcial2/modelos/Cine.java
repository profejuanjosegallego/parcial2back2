package com.example.parcial2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cines")

public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;


    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_detalle")
    @JsonManagedReference(value = "relacioncineydetalle")
    private DetalleCine detalleCine;

    @OneToMany(mappedBy = "cine", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "relacionsalaycine")
    private List<Sala> salas = new ArrayList<>();

    public Cine() {
    }

    public Cine(Integer id, String nombre, DetalleCine detalleCine, List<Sala> salas) {
        this.id = id;
        this.nombre = nombre;
        this.detalleCine = detalleCine;
        this.salas = salas;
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
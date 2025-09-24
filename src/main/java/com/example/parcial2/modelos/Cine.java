package com.example.parcial2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "cines")
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "nit", nullable = false, unique = true)
    private String nit;

    @OneToOne(mappedBy = "cine")
    @JsonBackReference(value = "RelacionCineDetalleCine")
    private DetalleCine detalleCine;

    @OneToMany(mappedBy = "cine")
    @JsonBackReference(value = "RelacionCineSala")
    private List<Sala> salas;

    public Cine() {
    }

    public Cine(DetalleCine detalleCine, List<Sala> salas, String nombre, String nit) {
        this.detalleCine = detalleCine;
        this.salas = salas;
        this.nombre = nombre;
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
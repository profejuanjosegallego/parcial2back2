package com.example.parcial2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "cines")
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(name = "nit", nullable = false, unique = true, length = 10)
    private String nit;

    @OneToOne(mappedBy = "cine")
    @JsonBackReference(value = "relacionentrecineydetallecine")
    private DetalleCine detalle;


    @OneToMany(mappedBy = "cine")
    @JsonManagedReference(value="relacionentrecineysalas")
    private List<Sala> salas;

    public Cine() {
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
}
package com.example.parcial2.modelos;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "cines")
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String nit;

    // Relación 1:1 con DetalleCine
    @OneToOne(mappedBy = "cine", cascade = CascadeType.ALL, orphanRemoval = true)
    private DetalleCine detalle;

    // Relación 1:N con Sala
    @OneToMany(mappedBy = "cine", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Sala> salas;

    // Constructor vacío
    public Cine() {}

    // Constructor lleno
    public Cine(Long id, String nombre, String nit, DetalleCine detalle, List<Sala> salas) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.detalle = detalle;
        this.salas = salas;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public DetalleCine getDetalle() { return detalle; }
    public void setDetalle(DetalleCine detalle) { this.detalle = detalle; }

    public List<Sala> getSalas() { return salas; }
    public void setSalas(List<Sala> salas) { this.salas = salas; }
}

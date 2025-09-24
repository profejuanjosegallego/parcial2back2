package com.example.parcial2.Modelos;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String nit;

    @OneToOne(mappedBy = "cine", cascade = CascadeType.ALL)
    private DetalleCine detalle;

    @OneToMany(mappedBy = "cine", cascade = CascadeType.ALL)
    private List<Sala> salas;

    // Constructores
    public Cine() {}

    public Cine(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
    }

    // Getters y setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }
}

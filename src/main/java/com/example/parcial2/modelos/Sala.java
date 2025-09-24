package com.example.parcial2.modelos;

import com.example.parcial2.ayudas.Tipo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, unique = false, length = 20)
    private String nombre;

    @Column(name = "capacidad", nullable = false, unique = false)
    private Integer capacidad;

    @Column(name = "tipo", nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private Tipo tipo; // 2D, 3D, IMAX...

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fk_cine",referencedColumnName = "id", nullable = false)
    @JsonManagedReference(value = "relacionentrecineysala")
    private Cine cine;

    public Sala() {
    }

    public Sala(Long id, String nombre, Integer capacidad, Tipo tipo, Cine cine) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.cine = cine;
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

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Cine getCine() {
        return cine;
    }

    public void setCine(Cine cine) {
        this.cine = cine;
    }
}

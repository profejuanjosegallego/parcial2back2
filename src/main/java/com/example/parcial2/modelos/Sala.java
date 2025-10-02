package com.example.parcial2.modelos;

import com.example.parcial2.ayudas.TipoSala;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, unique = false)
    private String nombre;

    @Column(name = "capacidad", nullable = false, unique = false)
    private Integer capacidad;

    @Column(name = "nombre", nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private TipoSala tipo; // 2D, 3D, IMAX...

    @ManyToOne
    @JoinColumn(name = "fk_cine", referencedColumnName = "id")
    @JsonBackReference(value = "relacioncineasala")
    private Cine cine;

    public Sala() {
    }

    public Sala(Integer id, String nombre, Integer capacidad, TipoSala tipo, Cine cine) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.cine = cine;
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

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public TipoSala getTipo() {
        return tipo;
    }

    public void setTipo(TipoSala tipo) {
        this.tipo = tipo;
    }

    public Cine getCine() {
        return cine;
    }

    public void setCine(Cine cine) {
        this.cine = cine;
    }
}

package com.example.parcial2;

import com.example.parcial2.ayudas.TipoCine;
import jakarta.persistence.*;

@Entity
@Table(name = "salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", length = 50, nullable = false, unique = false)
    private String nombre;
    @Column(name = "capacidad", length = 50, nullable = false, unique = false)
    private Integer capacidad;
    @Column(name = "tipo", nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private TipoCine tipo; // 2D, 3D, IMAX...

    public Sala() {
    }

    public Sala(Long id, String nombre, Integer capacidad, TipoCine tipo, Cine cine) {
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

    public TipoCine getTipo() {
        return tipo;
    }

    public void setTipo(TipoCine tipo) {
        this.tipo = tipo;
    }

    public Cine getCine() {
        return cine;
    }

    public void setCine(Cine cine) {
        this.cine = cine;
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cine_id", nullable = false)
    private Cine cine;
}

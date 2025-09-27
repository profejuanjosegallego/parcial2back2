package com.example.parcial2.modelos;

import com.example.parcial2.ayudas.Tipos;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre" , length = 100, nullable = true)
    private String nombre;
    @Column(name = "capacidad", length = 10, nullable = true)
    private Integer capacidad;

    @Column(name = "tipo", length = 10, nullable = true)
    @Enumerated(EnumType.ORDINAL)
    private Tipos tipos; // 2D, 3D, IMAX...

    @ManyToOne
    @JoinColumn(name = "fk_cine", referencedColumnName = "id")
    @JsonBackReference(value = "relacioncinesala")
    private Cine cine;

    public Sala() {}

    public Sala(Long id, String nombre, Integer capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public Integer getCapacidad() {return capacidad;}
    public void setCapacidad(Integer capacidad) {this.capacidad = capacidad;}
}

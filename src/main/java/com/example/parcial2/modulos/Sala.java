package com.example.parcial2.modulos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length =10)
    private String nombre;
    @Column(nullable = false,length =100)
    private Integer capacidad;
    @Column(nullable = false,length =10)
    private String tipo; // 2D, 3D, IMAX...

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cine_id", nullable = false)
    @JsonBackReference(value = "referenciaSalasCine")
    private Cine cine;
}

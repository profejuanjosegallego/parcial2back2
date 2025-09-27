package com.example.parcial2.modulos;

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
    @Column(nullable = false,length = 50)
    private String nombre;
    @Column(nullable = false,length = 10)
    private String nit;


    @OneToOne(mappedBy = "cine")
    @JsonBackReference(value = "referenciaCineDetalleCine")
    private DetalleCine detalle;

    @OneToMany(mappedBy = "cine")
    @JsonManagedReference(value = "referenciaSalasCine")
    private List<Sala> salas;
}
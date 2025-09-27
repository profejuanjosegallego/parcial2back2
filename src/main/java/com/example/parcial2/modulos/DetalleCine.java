package com.example.parcial2.modulos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 100)
    private String direccion;
    @Column(nullable = false,length = 20)
    private String ciudad;
    @Column(nullable = false,length =10)
    private String telefono;

    @OneToOne
    @JoinColumn(name = "cine_id", nullable = false, unique = true)
    @JsonManagedReference(value = "referenciaCineDetalleCine")
    private Cine cine;
}

package com.example.parcial2.modelos;

import com.example.parcial2.modelos.Cine;
import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "direccion", length = 50, nullable = false, unique = false)
    private String direccion;
    @Column(name = "ciudad", length = 50, nullable = false, unique = false)
    private String ciudad;
    @Column(name = "telefono", length = 50, nullable = false, unique = false)
    private String telefono;

    @OneToOne(mappedBy = "cine")
    @JoinColumn(name = "id", nullable = false, unique = true)
    private Cine cine;
}

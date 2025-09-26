package com.example.parcial2.modelos;

import jakarta.persistence.*; // Paquete de JPA
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "salas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer capacidad;
    private String tipo; // 2D, 3D, IMAX...

    // Relación ManyToOne con Cine. fetch=LAZY es el valor por defecto en ManyToOne.
    @ManyToOne(optional = false)
    @JoinColumn(name = "cine_id", nullable = false)
    private Cine cine; // La clave foránea apunta a Cine.
}
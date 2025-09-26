package com.example.parcial2.modelos;

import jakarta.persistence.*; // Paquete de JPA
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "detalles_cine")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String direccion;
    private String ciudad;
    private String telefono;

    // Relación OneToOne (Propietaria). Contiene la clave foránea (cine_id).
    @OneToOne
    @JoinColumn(name = "cine_id", nullable = false, unique = true)
    private Cine cine;
}
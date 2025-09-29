package com.example.parcial2.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")

public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "direccion", length = 80, nullable = false, unique = false)
    private String direccion;
    @Column(name = "ciudad", length = 20, nullable = false, unique = false)
    private String ciudad;
    @Column(name = "telefono", length = 12, nullable = false, unique = false)
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "cine_id", nullable = false, unique = false)
    private Cine cine;


    public DetalleCine() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Cine getCine() {
        return cine;
    }

    public void setCine(Cine cine) {
        this.cine = cine;
    }
}

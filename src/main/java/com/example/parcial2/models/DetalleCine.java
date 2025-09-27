package com.example.parcial2.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "direccion", length = 100, nullable = false)
    private String direccion;

    @Column(name = "ciudad", length = 50, nullable = false)
    private String ciudad;

    @Column(name = "telefono", length = 15, nullable = false)
    private String telefono;

    // One to one with Cine
    @OneToOne
    @JoinColumn(name = "fk_cine", referencedColumnName = "id", nullable = false, unique = true)
    @JsonManagedReference(value = "relacionDetalleCineCine")
    private Cine cine;

    public DetalleCine() {
    }

    public DetalleCine(Long id, String direccion, String ciudad, String telefono, Cine cine) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.cine = cine;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

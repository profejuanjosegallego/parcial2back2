package com.example.parcial2.modelos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "direccion", nullable = false, unique = false, length = 50)
    private String direccion;

    @Column(name = "ciudad", nullable = false, unique = false)
    private String ciudad;

    @Column(name = "telefono", nullable = false, unique = false)
    private String telefono;

    @OneToOne
    @JoinColumn(name = "cine_id", referencedColumnName = "id")
    @JsonManagedReference(value="relacionentrecineydetallecine")
    private Cine cine;

    public DetalleCine() {
    }

    public DetalleCine(Long id, String direccion, String ciudad, String telefono) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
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
}

package com.example.parcial2.modelos.dtos;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.Sala;
import java.util.List;

public class CineDTO {
    private String nombre;
    private DetalleCine detalleCine;
    private List<Sala> salas;
    private String nit;

    public CineDTO() {
    }

    public CineDTO(DetalleCine detalleCine, List<Sala> salas, String nombre, String nit) {
        this.detalleCine = detalleCine;
        this.salas = salas;
        this.nombre = nombre;
        this.nit = nit;
    }

    public DetalleCine getDetalleCine() {
        return detalleCine;
    }

    public void setDetalleCine(DetalleCine detalleCine) {
        this.detalleCine = detalleCine;
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public void setSalas(List<Sala> salas) {
        this.salas = salas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }
}

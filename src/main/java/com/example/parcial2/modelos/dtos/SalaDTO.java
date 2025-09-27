package com.example.parcial2.modelos.dtos;

public class SalaDTO {
    private Long id;
    private String nombre;
    private Integer capacidad;
    private String tipo;
    private String nombreCine;

    public SalaDTO() {}

    public SalaDTO(Long id, String nombre, Integer capacidad, String tipo, String nombreCine) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.nombreCine = nombreCine;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNombreCine() { return nombreCine; }
    public void setNombreCine(String nombreCine) { this.nombreCine = nombreCine; }
}

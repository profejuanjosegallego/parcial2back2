package com.example.parcial2.models.DTOs;

public class CineDTO {
  private Long id;
  private String nombre;
  private String nit;
  private String ciudad;
  private String tiposala;

  public CineDTO() {
  }

  public CineDTO(Long id, String nombre, String nit, String ciudad, String tiposala) {
    this.id = id;
    this.nombre = nombre;
    this.nit = nit;
    this.ciudad = ciudad;
    this.tiposala = tiposala;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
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

  public String getCiudad() {
    return ciudad;
  }

  public void setCiudad(String ciudad) {
    this.ciudad = ciudad;
  }

  public String getTiposala() {
    return tiposala;
  }

  public void setTiposala(String tiposala) {
    this.tiposala = tiposala;
  }
}

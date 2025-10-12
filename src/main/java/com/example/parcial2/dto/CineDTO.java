package com.example.parcial2.dto;

public class CineDTO {
    private Long id;
    private String nombre;
    private String nit;
    private Long detalleId;

    public CineDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public Long getDetalleId() { return detalleId; }
    public void setDetalleId(Long detalleId) { this.detalleId = detalleId; }

    public static com.example.parcial2.dto.CineDTO builderFrom(com.example.parcial2.Cine c) {
        return com.example.parcial2.mappers.CineMapper.toDto(c);
    }
}

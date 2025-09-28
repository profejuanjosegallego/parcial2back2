package com.example.parcial2.repositorios;

import com.example.parcial2.modulos.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICineRepositorio extends JpaRepository<Cine, Long> {

    // Buscar por nombre del cine
    List<Cine> findByNombre(String nombre);

    // Buscar por nit del cine
    List<Cine> findByNit(String nit);

    // Buscar por id del detalle
    List<Cine> findByDetalle_Id(Long idDetalle);

    // Buscar por ciudad (desde DetalleCine)
    List<Cine> findByDetalle_Ciudad(String ciudad);

    // Buscar por dirección (desde DetalleCine)
    List<Cine> findByDetalle_Direccion(String direccion);

    // Buscar por teléfono (desde DetalleCine)
    List<Cine> findByDetalle_Telefono(String telefono);

    // Buscar cines que tengan salas con capacidad específica
    List<Cine> findBySalas_Capacidad(Integer capacidad);

    // Buscar cines que tengan salas de cierto tipo (2D, 3D, IMAX)
    List<Cine> findBySalas_Tipo(String tipo);
}

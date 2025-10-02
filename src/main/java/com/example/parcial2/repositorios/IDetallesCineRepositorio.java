package com.example.parcial2.repositorios;

import com.example.parcial2.ayudas.Ciudades;
import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDetallesCineRepositorio extends JpaRepository<DetalleCine, Integer> {
    DetalleCine findByCiudad(Ciudades ciudad);
}

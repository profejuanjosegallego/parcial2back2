package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, Integer> {

    List<DetalleCine> findByDireccion(String direccion);
    List<DetalleCine> findByCiudad(String ciudad);
    Optional<DetalleCine> findByTelefono(String telefono);



}

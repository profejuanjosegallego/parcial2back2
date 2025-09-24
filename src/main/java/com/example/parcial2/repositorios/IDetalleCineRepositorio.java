package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {

    /// Buscar por DIRECCIÓN:
    Optional<DetalleCine> findByDireccion(String direccion);

    /// Buscar por CIUDAD:
    List<DetalleCine> findByCiudad(String ciudad);

}

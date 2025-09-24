package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, Integer> {

    Optional<DetalleCine> findByTelefono (String telefono);

    List<DetalleCine> findByCiudad (String ciudad);
}

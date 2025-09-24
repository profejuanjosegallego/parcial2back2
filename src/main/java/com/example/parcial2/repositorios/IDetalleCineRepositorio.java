package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IDetalleCineRepositorio {
    List<DetalleCine> findByDirrecion(String dirrecion);
    List<DetalleCine> findByTelefono(String telefono);
    List<DetalleCine> findByciudad(String ciudad);

    Object save(DetalleCine detalleCine);
}
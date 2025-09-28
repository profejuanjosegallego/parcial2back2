package com.example.parcial2.repositorios;

import com.example.parcial2.modulos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine,Long> {

    List<DetalleCine> findByCiudad(String ciudad);
    List<DetalleCine> findByCine_Id(Long cineId);
    List<DetalleCine> findByCine_Nombre(String nombre);
}

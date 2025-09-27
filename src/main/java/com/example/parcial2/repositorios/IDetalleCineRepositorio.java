package com.example.parcial2.repositorios;

import com.example.parcial2.modulos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine,Long> {

      List<DetalleCine> findByNmbreCine(String nombre);

      Optional<DetalleCine>findByid(Long id);

      List<DetalleCine> findByCiudad(String ciudad);
}

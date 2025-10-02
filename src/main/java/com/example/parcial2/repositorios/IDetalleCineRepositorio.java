package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {


    Optional<DetalleCine> findByTelefono(Integer telefono);

    boolean existsByTelefono(Integer telefono);


    Optional<DetalleCine> findByCine_Nit(String nit);
    Optional<DetalleCine> findByCine_Id(Long cineId);
}

package com.example.parcial2.repositorio;

import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IRepositorioDetalleCine extends JpaRepository<DetalleCine, Long> {

    List<DetalleCine> findByCiudad(String ciudad);
}



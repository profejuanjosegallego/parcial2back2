package com.example.parcial2.repositorios;


import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, String> {

    //BUSCAR POR CIUDAD
    List<DetalleCine> findByCiudad(String ciudad);

}

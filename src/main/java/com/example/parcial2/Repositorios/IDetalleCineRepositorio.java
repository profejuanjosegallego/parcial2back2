package com.example.parcial2.Repositorios;

import com.example.parcial2.Modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IDetalleCineRepositorio extends JpaRepository <DetalleCine,Integer>{
    Optional<DetalleCine>finByDireccion(String direccion);
}

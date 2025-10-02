package com.example.parcial2.repositorios;

import com.example.parcial2.ayudas.Tipo;
import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ISalaRepositorio extends JpaRepository<Sala, Long> {


    List<Sala> findByCapacidad(Integer capacidad);


    List<Sala> findByTipo(Tipo tipo);                 // por enum 2D/3D/IMAX
    List<Sala> findByCine_Nit(String nit);            // todas las salas de un cine (por NIT)
    Optional<Sala> findByNombreAndCine_Nit(String nombre, String nit);
}

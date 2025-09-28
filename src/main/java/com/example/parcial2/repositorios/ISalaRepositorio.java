package com.example.parcial2.repositorios;

import com.example.parcial2.modulos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ISalaRepositorio extends JpaRepository<Sala,Long> {


    List<Sala> findByCapacidad(Integer capacidad);
    List<Sala> findByCine_Id(Long cineId);
    List<Sala> findByCine_Nombre(String nombreCine);

   }

package com.example.parcial2.repositories;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.parcial2.models.Cine;

import java.util.List;
import java.util.Optional;


@Repository
public interface ICineRepository extends JpaRepository<Cine, Long> {

  List<Cine>findByNombre(String nombre);

  Optional<Cine> findById(Long id);

}

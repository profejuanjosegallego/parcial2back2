package com.example.parcial2.repository;

import com.example.parcial2.model.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DetalleCineRepository extends  JpaRepository<DetalleCine,Long>{

    DetalleCine findByCiudad (String ciudad);
}

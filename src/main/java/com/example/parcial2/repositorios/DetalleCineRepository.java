package com.example.parcial2.repositorios;

import com.example.parcial2.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleCineRepository extends JpaRepository<DetalleCine, Long> {
    @Query("SELECT d FROM DetalleCine d WHERE d.ciudad = ?1")
    DetalleCine findByCiudad(String ciudad);
}
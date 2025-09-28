package com.example.parcial2.repository;

import com.example.parcial2.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CineRepository extends JpaRepository<Cine, Long> {

    @Query("SELECT c FROM Cine c JOIN c.detalle d WHERE LOWER(d.ciudad) = LOWER(:ciudad)")
    List<Cine> findByCiudadIgnoreCase(@Param("ciudad") String ciudad);
}

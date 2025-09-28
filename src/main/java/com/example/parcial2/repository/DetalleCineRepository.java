package com.example.parcial2.repository;

import com.example.parcial2.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleCineRepository extends JpaRepository<DetalleCine, Long> {

    // Consulta personalizada: buscar detalles de cines por ciudad
    @Query("SELECT d FROM DetalleCine d WHERE UPPER(d.ciudad) = UPPER(:ciudad)")
    List<DetalleCine> findByCiudad(@Param("ciudad") String ciudad);

    // Consulta adicional: buscar detalles por dirección que contiene
    @Query("SELECT d FROM DetalleCine d WHERE UPPER(d.direccion) LIKE UPPER(CONCAT('%', :direccion, '%'))")
    List<DetalleCine> findByDireccionContaining(@Param("direccion") String direccion);
}

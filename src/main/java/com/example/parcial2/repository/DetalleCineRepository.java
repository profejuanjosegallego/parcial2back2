package com.example.parcial2.repository;

import com.example.parcial2.DetalleCine;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface DetalleCineRepository extends JpaRepository<DetalleCine, Long> {
    // Buscar detalles con aforo mayor o igual a un valor
    @Query("SELECT d FROM DetalleCine d WHERE d.aforo >= :minAforo")
    List<DetalleCine> findByAforoGreaterEqual(@Param("minAforo") Integer minAforo);
}

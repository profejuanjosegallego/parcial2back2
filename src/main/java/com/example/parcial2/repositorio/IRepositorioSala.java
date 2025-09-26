package com.example.parcial2.repositorio;

import com.example.parcial2.modelos.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IRepositorioSala extends JpaRepository<Sala, Long> {

    List<Sala> findByTipo(String tipo);
}

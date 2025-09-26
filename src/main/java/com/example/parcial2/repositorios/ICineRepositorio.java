package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.Cine;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICineRepositorio extends JpaRepository<Cine, Integer> {


    //BUSCAR POR NOMBRE DEL CINE
    Cine findByNombre(String nombre);

}

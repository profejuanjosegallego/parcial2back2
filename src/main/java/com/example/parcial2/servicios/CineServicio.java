package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDto;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.repositorios.ICineRepositorio;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CineServicio {

    @Autowired
private ICineRepositorio repositorio;
    @Autowired
    private IMapaCine mapa;

    public CineDto buscarCinePorNombre(String nombre) throws  Exception{
        try {

            Optional<Cine> cineNombre =  this.repositorio.findByNombre(nombre);
            if(cineNombre.isPresent()){

            return this.mapa.convertirCine_Dto(cineNombre.get());
            }
            else {
                throw  new Exception("No encontrado");
            }
        } catch (Exception error) {
            throw new Exception("Error" + error.getMessage());

        }

    }

public CineDto guardarCine (Cine datosFrontend) throws Exception{
    try {
        return this.mapa.convertirCine_Dto(this.repositorio.save(datosFrontend));
    } catch (Exception error) {
        throw new Exception("Error" + error.getMessage());

    }
}



}

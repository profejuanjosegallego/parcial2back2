package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.MensajeError;
import com.example.parcial2.ayudas.Tipo;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import com.example.parcial2.modelos.mapas.IMapaSala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalaServicio {

    @Autowired
    private ISalaRepositorio repositorio;

    @Autowired
    private IMapaSala mapa;

    //1. guardar
    public SalaDTO guardarSala(Sala datosSala) throws Exception{
        try{
            return this.mapa.convertir_a_dto(this.repositorio.save(datosSala));
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion() + error.getMessage());
        }
    }

    //2. buscar por tipo
    public List<SalaDTO>buscarporTipoSala(Tipo tipo)throws Exception{
        try {
            return this.mapa.convertir_lista_a_dto(this.repositorio.findByTipo(tipo));
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion() + error.getMessage());
        }
    }

    //3. por capacidad
    public SalaDTO buscarCapacidad (Integer capacidadABuscar)throws Exception{
        try{
            Optional<Sala> capacidadEncontrada=this.repositorio.findById(capacidadABuscar);
            if(capacidadEncontrada.isPresent()){ //Lo encontre
                return this.mapa.convertir_a_dto(capacidadEncontrada.get());
            }else{ //No lo encontre
                throw new Exception(MensajeError.DATO_NO_ENCONTRADO.getDescripcion());
            }
        }catch(Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion()+error.getMessage());
        }
    }

    //4. todos las salas

    public List<SalaDTO>buscarTodasLasSalas()throws Exception{
        try {
            return this.mapa.convertir_lista_a_dto(this.repositorio.findAll());
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion() + error.getMessage());
        }
    }



}

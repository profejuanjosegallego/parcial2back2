package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.MensajeError;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CineServicio {
    @Autowired
    private ICineRepositorio repositorio;
    @Autowired
    private IMapaCine mapa;

    //1.Guardar
    public CineDTO guardarCine (Cine datosCine) throws Exception {
        try{
            return  this.mapa.convertir_a_dto(this.repositorio.save(datosCine));
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion() + error.getMessage());
        }

    }

    //2. Buscar por Nit
    public CineDTO buscarCinePorNit(String NitCineAbuscar)throws Exception{
        try{
            Optional<Cine>cineEncontrado=this.repositorio.findByNit(NitCineAbuscar);
            if (cineEncontrado.isPresent()){
                return this.mapa.convertir_a_dto(cineEncontrado.get());
            }else {
                throw new Exception(MensajeError.DATO_NO_ENCONTRADO.getDescripcion());
            }
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion() + error.getMessage());
        }
    }

    //3 . buscar por nombre
    public List <CineDTO> buscarCinePorNombre(String nombre)throws Exception{
        try{
            return this.mapa.convertir_lista_a_dto(this.repositorio.findBynombre(nombre));
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion() + error.getMessage());
        }
    }

    //4.Buscar todos los cine
    public List<CineDTO> buscarTodosLosCines() throws Exception{
        try{
            return this.mapa.convertir_lista_a_dto(this.repositorio.findAll());
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion()+ error.getMessage());
        }
    }







}

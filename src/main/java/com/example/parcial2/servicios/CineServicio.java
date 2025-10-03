package com.example.parcial2.servicios;

//import com.example.parcial2.ayudas.MensajeError

import com.example.parcial2.ayudas.MensajeError;
import com.example.parcial2.dtos.CineDTO;
import com.example.parcial2.mapper.IMapaCine;
import com.example.parcial2.modelos.Cine;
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

    //Guardar Cine
    public CineDTO guardarCine (CineDTO datosCine) throws Exception{
        try {
            Cine cineEntidad = this.mapa.convertirDtoAModelo(datosCine);
            Cine cineGuardado = this.repositorio.save(cineEntidad);
            return this.mapa.convertirModeloADto(cineGuardado);
        }catch (Exception error){
            throw new Exception("Error" + error.getMessage());
        }
    }

    //Buscar por ID
    public CineDTO buscarPorId(Integer idCineABuscar) throws Exception{
        try{
            Optional<Cine> cineEncontrado = this.repositorio.findById(idCineABuscar);
            if(cineEncontrado.isPresent()){
                return this.mapa.convertirModeloADto(cineEncontrado.get());
            }else{
                throw new Exception(MensajeError.CINE_NO_ENCONTRADO.getDescripcion());
            }
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion());
        }
    }

    //Buscar Por Nombre
    public List<CineDTO> buscarPorNombre() throws Exception{
        try {
            return this.mapa.convertirListaADto(this.repositorio.findAll());
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion());
        }
    }

    //Buscar Por Ciudad
    public List<CineDTO> buscarPorCiudad() throws Exception{
        try {
            return this.mapa.convertirListaADto(this.repositorio.findAll());
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion());
        }
    }


}

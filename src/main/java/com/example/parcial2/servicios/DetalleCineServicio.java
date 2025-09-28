package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.MensajeError;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.DetalleCineDTO;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.modelos.mapas.IMapaDetalleCine;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleCineServicio {

    @Autowired
    private IDetalleCineRepositorio repositorio;

    @Autowired
    private IMapaDetalleCine mapa;

    //1. guardar
    public DetalleCineDTO guardarDetalleCine (DetalleCine datosDetalleCine)throws Exception{
        try {
            return this.mapa.convertir_a_dto(this.repositorio.save(datosDetalleCine));
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion() + error.getMessage());
        }
    }


    //2. buscar por direccion

    public List<DetalleCineDTO>buscarCinePorDireccion(String direccion)throws Exception{
        try {
            return this.mapa.convertir_lista_a_DTO(this.repositorio.findByDireccion(direccion));
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion()+ error.getMessage());
        }
    }

    //3.Buscar por ciudad
    public List<DetalleCineDTO>buscarCinePorCiudad(String ciudad)throws Exception{
        try {
            return this.mapa.convertir_lista_a_DTO(this.repositorio.findByCiudad(ciudad));
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion()+ error.getMessage());
        }
    }

    //4.Buscar pro telefono
    public DetalleCineDTO buscarPorTelefono(String telefonoCineABuscar)throws Exception{
        try{
            Optional<DetalleCine>telefonoCineEncontrado=this.repositorio.findByTelefono(telefonoCineABuscar);
            if (telefonoCineEncontrado.isPresent()){
                return this.mapa.convertir_a_dto(telefonoCineEncontrado.get());
            }else {
                throw new Exception(MensajeError.DATO_NO_ENCONTRADO.getDescripcion());
            }
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion()+ error.getMessage());
        }


    }

    public List<DetalleCineDTO>buscartodosLosDetalles()throws Exception{
        try {
            return this.mapa.convertir_lista_a_DTO(this.repositorio.findAll());
        }catch (Exception error){
            throw new Exception(MensajeError.ERROR_GENERAL_API.getDescripcion()+ error.getMessage());
        }
    }

}

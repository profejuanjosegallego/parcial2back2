package com.example.parcial2.servicios;

import com.example.parcial2.modulos.Cine;
import com.example.parcial2.modulos.dtos.CineDto;
import com.example.parcial2.modulos.mapas.IMapaCine;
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

    // Guardar cine
    public CineDto guardarCine(Cine datosCine) throws Exception {
        try {
            return this.mapa.convertirModeloADto(this.repositorio.save(datosCine));
        } catch (Exception error) {
            throw new Exception("Error al guardar cine: " + error.getMessage());
        }
    }

    // Buscar por ID
    public CineDto buscarCinePorId(Long idCine) throws Exception {
        try {
            Optional<Cine> cineEncontrado = this.repositorio.findById(idCine);
            if (cineEncontrado.isPresent()) {
                return this.mapa.convertirModeloADto(cineEncontrado.get());
            } else {
                throw new Exception("Cine no encontrado con id: " + idCine);
            }
        } catch (Exception error) {
            throw new Exception("Error al buscar cine: " + error.getMessage());
        }
    }

    // Buscar todos
    public List<CineDto> buscarTodosLosCines() throws Exception {
        try {
            return this.repositorio.findAll()
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al listar cines: " + error.getMessage());
        }
    }

    // Buscar por nombre
    public List<CineDto> buscarCinesPorNombre(String nombre) throws Exception {
        try {
            return this.repositorio.findByNombre(nombre)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por nombre: " + error.getMessage());
        }
    }

    // Buscar por NIT
    public List<CineDto> buscarCinesPorNit(String nit) throws Exception {
        try {
            return this.repositorio.findByNit(nit)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por NIT: " + error.getMessage());
        }
    }

    // Buscar por ID de DetalleCine
    public List<CineDto> buscarCinesPorDetalle(Long idDetalle) throws Exception {
        try {
            return this.repositorio.findByDetalle_Id(idDetalle)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por detalle: " + error.getMessage());
        }
    }

    // Buscar por ciudad (en DetalleCine)
    public List<CineDto> buscarCinesPorCiudad(String ciudad) throws Exception {
        try {
            return this.repositorio.findByDetalle_Ciudad(ciudad)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por ciudad: " + error.getMessage());
        }
    }

    // Buscar por dirección
    public List<CineDto> buscarCinesPorDireccion(String direccion) throws Exception {
        try {
            return this.repositorio.findByDetalle_Direccion(direccion)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por dirección: " + error.getMessage());
        }
    }

    // Buscar por teléfono
    public List<CineDto> buscarCinesPorTelefono(String telefono) throws Exception {
        try {
            return this.repositorio.findByDetalle_Telefono(telefono)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por teléfono: " + error.getMessage());
        }
    }

    // Buscar por capacidad de sala
    public List<CineDto> buscarCinesPorCapacidadDeSala(Integer capacidad) throws Exception {
        try {
            return this.repositorio.findBySalas_Capacidad(capacidad)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por capacidad de sala: " + error.getMessage());
        }
    }

    // Buscar por tipo de sala
    public List<CineDto> buscarCinesPorTipoDeSala(String tipo) throws Exception {
        try {
            return this.repositorio.findBySalas_Tipo(tipo)
                    .stream()
                    .map(this.mapa::convertirModeloADto)
                    .toList();
        } catch (Exception error) {
            throw new Exception("Error al buscar cines por tipo de sala: " + error.getMessage());
        }
    }
}

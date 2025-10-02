package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.dtos.ActualizarCineDTO;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    private ICineRepositorio repositorio;

    @Autowired
    private IMapaCine mapa;


    public ActualizarCineDTO actualizarPorNit(String nit, ActualizarCineDTO dto) throws Exception {
        try {
            Cine cine = repositorio.findByNit(nit)
                    .orElseThrow(() -> new Exception("Cine no encontrado con NIT=" + nit));

            if (dto.getNombre() != null) cine.setNombre(dto.getNombre());

            if (cine.getDetallecine() == null) {
                DetalleCine dc = new DetalleCine();
                dc.setCine(cine);          // importante: back-reference
                cine.setDetallecine(dc);
            }

            if (dto.getDireccion() != null) cine.getDetallecine().setDireccion(dto.getDireccion());
            if (dto.getCiudad()    != null) cine.getDetallecine().setCiudad(dto.getCiudad());

            if (dto.getTelefono() != null && !dto.getTelefono().isBlank()) {
                try {
                    // Mantén solo dígitos por si vienen espacios, +, etc.
                    String soloDigitos = dto.getTelefono().replaceAll("\\D", "");
                    Integer tel = Integer.valueOf(soloDigitos);
                    cine.getDetallecine().setTelefono(tel);
                } catch (NumberFormatException nfe) {
                    throw new Exception("Teléfono inválido: " + dto.getTelefono());
                }
            }

            Cine guardado = repositorio.save(cine);
            return mapa.convertirModeloADto(guardado);
        } catch (Exception error) {
            throw new Exception("Error " + error.getMessage());
        }
    }


    public ActualizarCineDTO actualizarPorNitPermitindoCambio(String nitActual, ActualizarCineDTO dto) throws Exception {
        try {
            Cine cine = repositorio.findByNit(nitActual)
                    .orElseThrow(() -> new Exception("Cine no encontrado con NIT=" + nitActual));

            if (dto.getNombre() != null) cine.setNombre(dto.getNombre());

            if (cine.getDetallecine() == null) {
                DetalleCine dc = new DetalleCine();
                dc.setCine(cine);
                cine.setDetallecine(dc);
            }
            if (dto.getDireccion() != null) cine.getDetallecine().setDireccion(dto.getDireccion());
            if (dto.getCiudad()    != null) cine.getDetallecine().setCiudad(dto.getCiudad());

            if (dto.getTelefono() != null && !dto.getTelefono().isBlank()) {
                try {
                    String soloDigitos = dto.getTelefono().replaceAll("\\D", "");
                    Integer tel = Integer.valueOf(soloDigitos);
                    cine.getDetallecine().setTelefono(tel);
                } catch (NumberFormatException nfe) {
                    throw new RuntimeException("Teléfono inválido: " + dto.getTelefono());
                }
            }

            if (dto.getNit() != null && !dto.getNit().equals(cine.getNit())) {
                if (repositorio.existsByNit(dto.getNit())) {
                    throw new Exception("Ya existe un cine con NIT=" + dto.getNit());
                }
                cine.setNit(dto.getNit());
            }

            Cine guardado = repositorio.save(cine);
            return mapa.convertirModeloADto(guardado);
        } catch (Exception error) {
            throw new Exception("Error " + error.getMessage());
        }
    }

    // --- (Opcional) Actualizar por ID ---
    public ActualizarCineDTO actualizarCine(Long id, ActualizarCineDTO dto) throws Exception {
        try {
            Cine cine = repositorio.findById(id)
                    .orElseThrow(() -> new Exception("Cine no encontrado con id=" + id));

            if (dto.getNombre() != null) cine.setNombre(dto.getNombre());

            if (dto.getNit() != null && !dto.getNit().equals(cine.getNit())) {
                if (repositorio.existsByNit(dto.getNit())) {
                    throw new Exception("Ya existe un cine con NIT=" + dto.getNit());
                }
                cine.setNit(dto.getNit());
            }

            if (cine.getDetallecine() == null) {
                DetalleCine dc = new DetalleCine();
                dc.setCine(cine);
                cine.setDetallecine(dc);
            }
            if (dto.getDireccion() != null) cine.getDetallecine().setDireccion(dto.getDireccion());
            if (dto.getCiudad()    != null) cine.getDetallecine().setCiudad(dto.getCiudad());

            if (dto.getTelefono() != null && !dto.getTelefono().isBlank()) {
                try {
                    String soloDigitos = dto.getTelefono().replaceAll("\\D", "");
                    Integer tel = Integer.valueOf(soloDigitos);
                    cine.getDetallecine().setTelefono(tel);
                } catch (NumberFormatException nfe) {
                    throw new Exception("Teléfono inválido: " + dto.getTelefono());
                }
            }

            Cine guardado = repositorio.save(cine);
            return mapa.convertirModeloADto(guardado);
        } catch (Exception error) {
            throw new Exception("Error " + error.getMessage());
        }
    }
}

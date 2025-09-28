package com.example.parcial2.repositorios;

import com.example.parcial2.modelos.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {

    /**
     * Busca una lista de detalles de cine por la ciudad especificada.
     *
     * @param ciudad El nombre de la ciudad por la que se desea filtrar.
     * @return Una {@link List} de {@link DetalleCine} que coinciden con la ciudad.
     */
    List<DetalleCine> findByCiudad(String ciudad);

    /**
     * Busca una lista de detalles de cine por el número de teléfono.
     *
     * @param telefono El número de teléfono por el que se desea filtrar.
     * @return Una {@link List} de {@link DetalleCine} que coinciden con el teléfono.
     */
    List<DetalleCine> findByTelefono(String telefono);

    /**
     * Busca una lista de detalles de cine por la dirección exacta.
     *
     * @param direccion La dirección completa por la que se desea filtrar.
     * @return Una {@link List} de {@link DetalleCine} que coinciden con la dirección.
     */
    List<DetalleCine> findByDireccion(String direccion);
}
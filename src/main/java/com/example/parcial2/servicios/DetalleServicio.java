package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.repositorios.ICineRepositorio;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleServicio {

        @Autowired
        private IDetalleCineRepositorio repositorio;

        public DetalleCine guardar(DetalleCine detalleCine) throws Exception {
            try {
                return repositorio.save(detalleCine);
            } catch (Exception error) {
                throw new Exception("Error: no se encontraron los detalles del cine", error);

            }
        }
}

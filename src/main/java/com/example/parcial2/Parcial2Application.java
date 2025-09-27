package com.example.parcial2;

import com.example.parcial2.dto.*;
import com.example.parcial2.service.CineService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class Parcial2Application {

    public static void main(String[] args) {
        SpringApplication.run(Parcial2Application.class, args);
    }

    // Bean que se ejecuta al iniciar la aplicación
    @Bean
    CommandLineRunner runner(CineService cineService) {
        return args -> {
            // 1. Creamos un detalle de cine
            var detalle = new DetalleCineDTO(null, 200, "604-123456", "10:00-22:00");

            // 2. Creamos un par de salas
            var sala1 = new SalaDTO(null, "Sala VIP", 80);
            var sala2 = new SalaDTO(null, "Sala Normal", 120);

            // 3. Creamos un cine con su detalle y salas
            var cine = new CineDTO(null, "Cine Estelar", "Calle Falsa 123",
                    detalle, Arrays.asList(sala1, sala2));

            // 4. Guardamos con el servicio
            CineDTO guardado = cineService.save(cine);

            // 5. Imprimimos en consola
            System.out.println("✅ Cine guardado con id: " + guardado.getId());
        };
    }
}

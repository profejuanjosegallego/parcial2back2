package com.example.parcial2.controller;

import com.example.parcial2.Cine;
import com.example.parcial2.DetalleCine;
import com.example.parcial2.Sala;
import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.dto.DetalleCineDTO;
import com.example.parcial2.dto.SalaDTO;
import com.example.parcial2.mapper.CineMapper;
import com.example.parcial2.mapper.DetalleCineMapper;
import com.example.parcial2.mapper.SalaMapper;
import com.example.parcial2.repository.CineRepository;
import com.example.parcial2.repository.DetalleCineRepository;
import com.example.parcial2.repository.SalaRepository;
import com.example.parcial2.service.CineService;
import com.example.parcial2.service.DetalleCineService;
import com.example.parcial2.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cinema")
public class CinemaController {

    @Autowired
    private CineService cineService;

    @Autowired
    private DetalleCineService detalleCineService;

    @Autowired
    private SalaService salaService;

    @Autowired
    private CineRepository cineRepository;

    @Autowired
    private DetalleCineRepository detalleCineRepository;

    @Autowired
    private SalaRepository salaRepository;

    @Autowired
    private CineMapper cineMapper;

    @Autowired
    private DetalleCineMapper detalleCineMapper;

    @Autowired
    private SalaMapper salaMapper;

    // Endpoint para crear datos de prueba
    @PostMapping("/crear-datos-prueba")
    public ResponseEntity<String> crearDatosPrueba() {
        try {
            // Crear cine
            Cine cine1 = new Cine("Cinema Nova Test", "900111222-T");
            Cine cineGuardado = cineService.guardar(cine1);

            // Crear detalle
            DetalleCine detalle = new DetalleCine(
                "Calle Test #123",
                "Ciudad Test",
                "555-1234",
                cineGuardado
            );
            detalleCineService.guardar(detalle);

            // Crear salas
            Sala sala1 = new Sala("Sala Test 1", 100, "2D", cineGuardado);
            Sala sala2 = new Sala("Sala Test 2", 150, "3D", cineGuardado);
            salaService.guardar(sala1);
            salaService.guardar(sala2);

            return ResponseEntity.ok("Datos de prueba creados exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Endpoints para consultar datos usando DTOs individuales
    @GetMapping("/cines")
    public List<CineDTO> obtenerTodosCines() {
        List<Cine> cines = cineRepository.findAll();
        return cineMapper.toDTOList(cines);
    }

    @GetMapping("/detalles")
    public List<DetalleCineDTO> obtenerTodosDetalles() {
        List<DetalleCine> detalles = detalleCineRepository.findAll();
        return detalleCineMapper.toDTOList(detalles);
    }

    @GetMapping("/salas")
    public List<SalaDTO> obtenerTodasSalas() {
        List<Sala> salas = salaRepository.findAll();
        return salaMapper.toDTOList(salas);
    }

    @GetMapping("/cines/por-nit/{nit}")
    public ResponseEntity<CineDTO> buscarPorNit(@PathVariable String nit) {
        return cineRepository.findByNit(nit)
                .map(cine -> ResponseEntity.ok(cineMapper.toDTO(cine)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/detalles/por-ciudad/{ciudad}")
    public List<DetalleCineDTO> buscarDetallesPorCiudad(@PathVariable String ciudad) {
        List<DetalleCine> detalles = detalleCineRepository.findByCiudad(ciudad);
        return detalleCineMapper.toDTOList(detalles);
    }

    @GetMapping("/salas/por-tipo/{tipo}")
    public List<SalaDTO> buscarSalasPorTipo(@PathVariable String tipo) {
        List<Sala> salas = salaRepository.findByTipo(tipo);
        return salaMapper.toDTOList(salas);
    }

    @GetMapping("/salas/capacidad-minima/{capacidad}")
    public List<SalaDTO> buscarSalasPorCapacidad(@PathVariable Integer capacidad) {
        List<Sala> salas = salaRepository.findByCapacidadMayorOIgual(capacidad);
        return salaMapper.toDTOList(salas);
    }

    // Endpoints para crear usando DTOs individuales
    @PostMapping("/cines")
    public ResponseEntity<CineDTO> crearCine(@RequestBody CineDTO cineDTO) {
        try {
            CineDTO cineGuardado = cineService.guardar(cineDTO);
            return ResponseEntity.ok(cineGuardado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/detalles")
    public ResponseEntity<DetalleCineDTO> crearDetalle(@RequestBody DetalleCineDTO detalleCineDTO) {
        try {
            DetalleCineDTO detalleGuardado = detalleCineService.guardar(detalleCineDTO);
            return ResponseEntity.ok(detalleGuardado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/salas")
    public ResponseEntity<SalaDTO> crearSala(@RequestBody SalaDTO salaDTO) {
        try {
            SalaDTO salaGuardada = salaService.guardar(salaDTO);
            return ResponseEntity.ok(salaGuardada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Endpoint de estado
    @GetMapping("/status")
    public ResponseEntity<String> status() {
        return ResponseEntity.ok("Cinema Nova API funcionando correctamente con H2 Database");
    }
}

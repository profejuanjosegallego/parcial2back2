import com.example.parcial2.model.Sala;
import com.example.parcial2.services.SalaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salas")

public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping
    public List<Sala> getAllSalas() {
        return salaService.getAllSalas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> getSalaById(@PathVariable Long id) {
        return salaService.getSalaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscarPorNombre")
    public List<Sala> getSalasByNombre(@RequestParam String nombre) {
        return salaService.getSalasByNombre(nombre);
    }

    @PostMapping
    public Sala saveSala(@RequestBody Sala sala) {
        return salaService.saveSala(sala);
    }

    @DeleteMapping("/{id}")
    public void deleteSala(@PathVariable Long id) {
        salaService.deleteSala(id);
    }
}


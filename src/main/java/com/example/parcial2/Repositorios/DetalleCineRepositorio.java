

import com.example.parcial2.DetalleCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleCineRepositorio extends JpaRepository<DetalleCine, Long> {
    // Asumiendo que la clave primaria de DetalleCine es de tipo Long
}
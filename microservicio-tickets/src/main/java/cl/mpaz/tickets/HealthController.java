package cl.mpaz.tickets;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

// Health check para monitores externos (UptimeBot / UptimeRobot).
// Hace una consulta real a la base de datos: si responde 200, el servicio y la BD están vivos,
// y además la actividad periódica evita que Neon suspenda la base por inactividad.
@RestController
@RequestMapping("/api/health")
public class HealthController {

    private final TicketRepository repositorio;

    public HealthController(TicketRepository repositorio) {
        this.repositorio = repositorio;
    }

    // GET /api/health -> 200 si todo funciona, 503 si la base no responde
    @GetMapping
    public Map<String, Object> estado() {
        try {
            long tickets = repositorio.count();
            return Map.of(
                    "status", "UP",
                    "db", "UP",
                    "tickets", tickets,
                    "hora", Instant.now().toString());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Base de datos no disponible");
        }
    }
}

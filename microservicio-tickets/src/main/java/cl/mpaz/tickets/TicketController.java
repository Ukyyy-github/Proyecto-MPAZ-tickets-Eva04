package cl.mpaz.tickets;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

// Expone el CRUD de tickets como API REST en /api/tickets
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketRepository repositorio;

    public TicketController(TicketRepository repositorio) {
        this.repositorio = repositorio;
    }

    // GET /api/tickets -> lista, del mas nuevo al mas antiguo
    @GetMapping
    public List<Ticket> listar() {
        return repositorio.findAll(Sort.by(Sort.Direction.DESC, "creadoEn"));
    }

    // GET /api/tickets/{id} -> un ticket, o 404 si no existe
    @GetMapping("/{id}")
    public Ticket obtener(@PathVariable Long id) {
        return repositorio.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket no encontrado"));
    }

    // POST /api/tickets -> crea un ticket (el id viene desde la app)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ticket crear(@Valid @RequestBody Ticket ticket) {
        if (ticket.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Falta el id del ticket");
        }
        return repositorio.save(ticket);
    }

    // PUT /api/tickets/{id} -> actualiza el ticket (si no existe, lo crea)
    @PutMapping("/{id}")
    public Ticket actualizar(@PathVariable Long id, @Valid @RequestBody Ticket nuevo) {
        nuevo.setId(id);
        return repositorio.save(nuevo);
    }

    // DELETE /api/tickets/{id} -> elimina, o 404 si no existe
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket no encontrado");
        }
        repositorio.deleteById(id);
    }
}
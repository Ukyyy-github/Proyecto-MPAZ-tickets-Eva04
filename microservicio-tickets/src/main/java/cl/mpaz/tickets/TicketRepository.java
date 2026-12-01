package cl.mpaz.tickets;

import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository ya trae guardar, buscar, listar y eliminar sin escribir SQL
public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
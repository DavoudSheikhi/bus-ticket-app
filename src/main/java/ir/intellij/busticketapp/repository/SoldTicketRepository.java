package ir.intellij.busticketapp.repository;

import ir.intellij.busticketapp.model.SoldTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SoldTicketRepository extends JpaRepository<SoldTicket, Long> {

}

package ir.intellij.busticketapp.repository;

import ir.intellij.busticketapp.model.SoldTicket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SoldTicketRepository extends JpaRepository<SoldTicket, Long> {
    List<SoldTicket> findByAppUserId(Long appUserId);

    SoldTicket findSoldTicketByTicketId(String ticketId);

    SoldTicket deleteSoldTicketByTicketId(String ticketId);
}

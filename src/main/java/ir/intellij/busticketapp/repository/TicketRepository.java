package ir.intellij.busticketapp.repository;

import ir.intellij.busticketapp.model.City;
import ir.intellij.busticketapp.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findTicketsByOriginAndDestinationAndTravelDate(City origin, City destination, LocalDate travelDate);

    Ticket findTicketByTripId(String tripId);
}

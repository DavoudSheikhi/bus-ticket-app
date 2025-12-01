package ir.intellij.busticketapp.service;

import ir.intellij.busticketapp.model.AppUser;
import ir.intellij.busticketapp.model.Gender;
import ir.intellij.busticketapp.model.SoldTicket;
import ir.intellij.busticketapp.model.Ticket;

public interface SoldTicketService {
    SoldTicket save(SoldTicket soldTicket);

    SoldTicket ticketToSoldTicket(Ticket ticket, String passengerName, Gender gender, AppUser appUser);

}

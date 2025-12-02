package ir.intellij.busticketapp.service;

import ir.intellij.busticketapp.dto.CancelTicketDto;
import ir.intellij.busticketapp.dto.SoldTicketRespDto;
import ir.intellij.busticketapp.dto.TotalInfoTicket;
import ir.intellij.busticketapp.model.AppUser;
import ir.intellij.busticketapp.model.Gender;
import ir.intellij.busticketapp.model.SoldTicket;
import ir.intellij.busticketapp.model.Ticket;

import java.util.List;


public interface SoldTicketService {
    SoldTicket save(SoldTicket soldTicket);

    SoldTicket ticketToSoldTicket(Ticket ticket, String passengerName, Gender gender, AppUser appUser);

    List<SoldTicket> findByAppUserId(Long appUserId);

    List<SoldTicketRespDto> soldTicketToRespDtoList(List<SoldTicket> soldTickets);

    SoldTicket findByTicketId(String ticketId);

    TotalInfoTicket soldTicketToTotalInfoTicket(SoldTicket soldTicket);

    void deleteSoldTicket(SoldTicket soldTicket);

    CancelTicketDto soldTicketToCancelTicketDto(SoldTicket soldTicket);
}

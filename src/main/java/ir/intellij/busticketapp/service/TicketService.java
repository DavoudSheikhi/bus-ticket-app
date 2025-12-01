package ir.intellij.busticketapp.service;

import ir.intellij.busticketapp.dto.TicketDtoResp;
import ir.intellij.busticketapp.dto.TicketSearchReq;
import ir.intellij.busticketapp.model.City;
import ir.intellij.busticketapp.model.Ticket;

import java.time.LocalDate;
import java.util.List;

public interface TicketService {
    List<Ticket> findAll();

    List<Ticket> findTicketsByOriginAndDestinationAndTravelDate(TicketSearchReq searchReq);

    List<TicketDtoResp> ticketListToTicketDtoRespList(List<Ticket> ticketList);
}

package ir.intellij.busticketapp.service;

import ir.intellij.busticketapp.dto.PurchaseTicketRequest;
import ir.intellij.busticketapp.dto.TicketDtoResp;
import ir.intellij.busticketapp.dto.TicketSearchReq;
import ir.intellij.busticketapp.model.Gender;
import ir.intellij.busticketapp.model.SoldTicket;
import ir.intellij.busticketapp.model.Ticket;

import java.util.List;

public interface TicketService {
    List<Ticket> findAll();

    List<Ticket> findTicketsByOriginAndDestinationAndTravelDate(TicketSearchReq searchReq);

    List<TicketDtoResp> ticketListToTicketDtoRespList(List<Ticket> ticketList);

    Ticket findTicketByTripId(PurchaseTicketRequest purchaseTicketRequest);

    Ticket saveTicket(Ticket ticket);




}

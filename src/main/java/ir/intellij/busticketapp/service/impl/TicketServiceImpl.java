package ir.intellij.busticketapp.service.impl;

import ir.intellij.busticketapp.dto.PurchaseTicketRequest;
import ir.intellij.busticketapp.dto.TicketDtoResp;
import ir.intellij.busticketapp.dto.TicketSearchReq;
import ir.intellij.busticketapp.model.City;
import ir.intellij.busticketapp.model.Gender;
import ir.intellij.busticketapp.model.SoldTicket;
import ir.intellij.busticketapp.model.Ticket;
import ir.intellij.busticketapp.repository.TicketRepository;
import ir.intellij.busticketapp.service.TicketService;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;

    @Autowired
    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    @Override
    public List<Ticket> findTicketsByOriginAndDestinationAndTravelDate(TicketSearchReq searchReq) {
        City origin = City.valueOf(searchReq.origin());
        City destination = City.valueOf(searchReq.destination());
        LocalDate travelDate = LocalDate.parse(searchReq.travelDate());
        return ticketRepository.findTicketsByOriginAndDestinationAndTravelDate(origin, destination, travelDate);
    }

    @Override
    public List<TicketDtoResp> ticketListToTicketDtoRespList(List<Ticket> ticketList) {
        return ticketList.stream()
                .sorted((t1, t2) -> t1.getDepartureTime().compareTo(t2.getDepartureTime()))
                .map(ticket -> new TicketDtoResp(
                        ticket.getOrigin(),
                        ticket.getDestination(),
                        ticket.getTravelDate(),
                        ticket.getDepartureTime(),
                        ticket.getTripId())
                )
                .toList();
    }

    @Override
    public Ticket findTicketByTripId(PurchaseTicketRequest purchaseTicketRequest) {
//        ToDo double Validation for purchaseTicketRequest....
        return ticketRepository.findTicketByTripId(purchaseTicketRequest.tripId());
    }

    @Override
    public Ticket saveTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }




}

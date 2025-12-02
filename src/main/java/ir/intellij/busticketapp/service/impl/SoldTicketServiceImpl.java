package ir.intellij.busticketapp.service.impl;

import ir.intellij.busticketapp.dto.CancelTicketDto;
import ir.intellij.busticketapp.dto.SoldTicketRespDto;
import ir.intellij.busticketapp.dto.TotalInfoTicket;
import ir.intellij.busticketapp.model.AppUser;
import ir.intellij.busticketapp.model.Gender;
import ir.intellij.busticketapp.model.SoldTicket;
import ir.intellij.busticketapp.model.Ticket;
import ir.intellij.busticketapp.repository.SoldTicketRepository;
import ir.intellij.busticketapp.service.SoldTicketService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SoldTicketServiceImpl implements SoldTicketService {
    private final SoldTicketRepository soldTicketRepository;

    @Override
    public SoldTicket save(SoldTicket soldTicket) {
        return soldTicketRepository.save(soldTicket);
    }

    public static String generateTicketCode() {
        String date = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String random = RandomStringUtils.randomAlphanumeric(5).toUpperCase();
        return "TICKET-" + date + "-" + random;
    }

    @Override
    public SoldTicket ticketToSoldTicket(Ticket ticket, String passengerName, Gender gender, AppUser appUser) {
        return SoldTicket.builder()
                .ticketId(generateTicketCode())
                .passengerName(passengerName)
                .gender(gender)
                .origin(ticket.getOrigin())
                .destination(ticket.getDestination())
                .travelDate(ticket.getTravelDate())
                .departureTime(ticket.getDepartureTime())
                .tripId(ticket.getTripId())
                .appUser(appUser)
                .build();
    }

    @Override
    public List<SoldTicket> findByAppUserId(Long appUserId) {
        return soldTicketRepository.findByAppUserId(appUserId);
    }

    @Override
    public List<SoldTicketRespDto> soldTicketToRespDtoList(List<SoldTicket> soldTickets) {
        return soldTickets.stream()
                .map(soldTicket -> new SoldTicketRespDto(
                        soldTicket.getTravelDate(),
                        soldTicket.getTicketId())
                ).toList();
    }

    @Override
    public SoldTicket findByTicketId(String ticketId) {
        return soldTicketRepository.findSoldTicketByTicketId(ticketId);
    }

    @Override
    public TotalInfoTicket soldTicketToTotalInfoTicket(SoldTicket soldTicket) {
        return new TotalInfoTicket(soldTicket.getTicketId(),
                soldTicket.getPassengerName(),
                soldTicket.getGender(),
                soldTicket.getOrigin(),
                soldTicket.getDestination(),
                soldTicket.getTravelDate(),
                soldTicket.getDepartureTime(),
                soldTicket.getTripId());
    }

    @Override
    public void deleteSoldTicket(SoldTicket soldTicket) {
        soldTicketRepository.delete(soldTicket);
    }

    @Override
    public CancelTicketDto soldTicketToCancelTicketDto(SoldTicket soldTicket) {
        return new CancelTicketDto(soldTicket.getPassengerName(),
                soldTicket.getGender(),
                soldTicket.getTicketId());
    }
}

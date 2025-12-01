package ir.intellij.busticketapp.controller;

import ir.intellij.busticketapp.dto.TicketDtoResp;
import ir.intellij.busticketapp.dto.TicketSearchReq;
import ir.intellij.busticketapp.model.City;
import ir.intellij.busticketapp.model.Ticket;
import ir.intellij.busticketapp.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;


    @GetMapping
    public String getTickets(@ModelAttribute TicketSearchReq searchReq, Model model) {

        List<Ticket> byOriginDestinationDate = ticketService.findTicketsByOriginAndDestinationAndTravelDate(searchReq);

        List<TicketDtoResp> ticketDtoResps = ticketService.ticketListToTicketDtoRespList(byOriginDestinationDate);
        model.addAttribute("tickets", ticketDtoResps);
        return "tickets";
    }


}
